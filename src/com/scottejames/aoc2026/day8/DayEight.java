package com.scottejames.aoc2026.day8;

import com.scottejames.aoc2026.util.AbstractDay;

import java.io.IOException;
import java.util.List;

public class DayEight extends AbstractDay {
    private List<String> data;
    private final String seed;
    private final long start;
    private final int length;

    private static final String SAMPLE = """
            Seed: abcde
            Password start: 60
            Password length: 8
            """;

    private char letterAt(long position) {

        // Keep jumping back until we land on one of the original seed letters
        while (!isInSeed(position)) {
            position = copiedFrom(position);
        }

        return seed.charAt((int) position);
    }

    private boolean isInSeed(long position) {
        return position < seed.length();
    }

    // Every letter after the seed is a copy of an earlier one. Find where that one is.
    private long copiedFrom(long position) {

        // Start with step 1, which adds 1 letter straight after the seed
        long step = 1;
        long firstAdded = seed.length();
        long lastAdded = firstAdded;

        // Move on a step at a time until we reach the one that added our letter
        while (position > lastAdded) {
            step = step + 1;
            firstAdded = lastAdded + 1;
            lastAdded = firstAdded + step - 1;     // step N adds N letters
        }

        // How far into the added letters are we? (0 = the first one)
        long offset = position - firstAdded;

        // Step N copied N letters, starting from the Nth letter (index N - 1)
        long firstCopied = step - 1;
        long lastCopied = firstCopied + step - 1;

        // They were added in reverse, so count back from the last one copied
        return lastCopied - offset;
    }

    public DayEight() throws IOException {
        super(8);
        //List<String> data = SAMPLE.lines().toList();
        data = getListString();
        seed = value(data.get(0));
        start = Long.parseLong(value(data.get(1)));
        length = Integer.parseInt(value(data.get(2)));
    }
    private static String value(String line) {
        return line.split(": ")[1].trim();
    }
    @Override
    public String solvePart1() {

        int from = (int) start - 1;      // the puzzle counts from 1, Java from 0
        int to = from + length;

        StringBuilder text = new StringBuilder(seed);
        for (int n = 1; text.length() < to; n++) {
            String piece = text.substring(n - 1, n - 1 + n);
            text.append(new StringBuilder(piece).reverse());
        }
        return text.substring(from, to);
    }

    @Override
    public String solvePart2() {

        long from = start + 100_000_000_000_000L - 1;
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(letterAt(from + i));
        }
        return password.toString();
    }
}
