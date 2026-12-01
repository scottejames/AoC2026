package com.scottejames.aoc2026.util;

import com.google.common.net.HttpHeaders;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class InputFetch {
    private String _year = "2026";
    private String _sessionToken;
    private final Path _puzzleCacheDir = Path.of("puzzleData");
    private final OkHttpClient _httpClient = new OkHttpClient();

    public static void main(String [] args)  {
        InputFetch i = new InputFetch("2026");
        String data = i.fetchPuzzleInput(1);
        System.out.println(data);
    }
    public InputFetch(){
    }
    public  InputFetch(String year) {
        _year = year;
    }

    public String fetchPuzzleInput(int day) {
        String data = null;
        try {
            data =  fetchPuzzleInputLocally(day);
            System.out.println("Retrieved data from local store");
        } catch (IOException e){
            System.err.printf("Could not get data for day %s locally\n", day);
        }
        if (data == null) {
            try {
                data = fetchPuzzleInputRemote(day);
                System.out.println("Retrieved data from remote store");
                storePuzzleInputLocally(day, data);
            } catch (IOException e) {
                System.err.println("Could not get (or store!) data for day remotely" + e.toString());
            }
        }
        return data;
    }
    public void storePuzzleInputLocally(int day, String input) throws IOException {
        Files.createDirectories(_puzzleCacheDir);
        var cache = _puzzleCacheDir.resolve(String.valueOf(day));
        Files.writeString(cache,input);
    }
    public String fetchPuzzleInputLocally(int day) throws IOException {
        return Files.readString(_puzzleCacheDir.resolve(String.valueOf(day)));

    }
    public String fetchPuzzleInputRemote(int day) throws IOException {

        var request = new Request.Builder()
                .url(getRemotePuzzleInputUrl(day))
                .header(HttpHeaders.COOKIE, "session=" + getSessionToken())
                .get()
                .build();


        try (var response = _httpClient.newCall(request).execute()) {
            if (response.code() != 200) {
                throw new IOException("Request was not successful. Status code = " + response.code());
            }
            var body = response.body();
            if (body == null) {
                throw new IOException("Request body was empty");
            }
            return body.string();
        }
    }

    HttpUrl getRemotePuzzleInputUrl(int day) {
        System.err.printf("Getting info for %s ", day);
        return HttpUrl.get("https://adventofcode.com/" + _year + "/day/" + day + "/input");
    }
    synchronized String  getSessionToken() throws IOException {
        if (_sessionToken == null) {
            _sessionToken = readSessionToken(System.getenv("AOC_SESSION"), ENV_FILE);
        }
        return _sessionToken;
    }

    static final Path ENV_FILE = Path.of(System.getProperty("user.home"), ".config", "aoc2026", ".env");

    /** Session token from the AOC_SESSION env var if set, otherwise from AOC_SESSION=... in the .env file. */
    static String readSessionToken(String envValue, Path envFile) throws IOException {
        if (envValue != null && !envValue.isBlank()) {
            return envValue.trim();
        }
        if (Files.exists(envFile)) {
            for (String line : Files.readAllLines(envFile)) {
                line = line.trim();
                if (line.startsWith("AOC_SESSION=")) {
                    String value = line.substring("AOC_SESSION=".length()).trim();
                    if (value.length() >= 2 && (value.startsWith("\"") || value.startsWith("'"))
                            && value.endsWith(value.substring(0, 1))) {
                        value = value.substring(1, value.length() - 1);
                    }
                    if (!value.isEmpty()) return value;
                }
            }
        }
        throw new IOException("No AOC_SESSION set: export it or add it to " + envFile);
    }
}
