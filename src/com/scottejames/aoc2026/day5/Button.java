package com.scottejames.aoc2026.day5;

import java.util.List;
import java.util.regex.Pattern;

public interface Button {
    record Append(String digits) implements Button {
    }

    record Multiply(long n) implements Button {
    }

    record Divide(long n) implements Button {
    }

    record Replace(String from, String to) implements Button {
    }

    record Octal() implements Button {
    }

    record Backspace() implements Button {
    }

    Pattern TOKEN = Pattern.compile("\\[([^\\]]+)\\]");

    static List<Button> parseAll(String input) {
        return TOKEN.matcher(input).results()
                .map(m -> parse(m.group(1)))
                .toList();
    }

    static Button parse(String token) {
        if (token.equals("oct")) return new Octal();
        if (token.equals("bksp")) return new Backspace();
        if (token.startsWith("*")) return new Multiply(Long.parseLong(token.substring(1)));
        if (token.startsWith("/")) return new Divide(Long.parseLong(token.substring(1)));
        if (token.contains("->")) {
            String[] parts = token.split("->");
            return new Replace(parts[0], parts[1]);
        }
        if (token.matches("\\d+")) return new Append(token);
        throw new IllegalArgumentException("Unknown button: " + token);
    }

    static long press(long value, Button button) {
        return switch (button) {
            case Multiply(long n) -> value * n;
            case Replace(String from, String to) -> Long.parseLong(Long.toString(value).replace(from, to));
            case Append(String digits) -> Long.parseLong(value + digits);
            case Octal() -> Long.parseLong(Long.toOctalString(value));
            case Backspace() -> value / 10;
            case Divide(long n) -> value / n;
            default -> throw new IllegalStateException("Unexpected value: " + button);
        };
    }

    ;
}
