package com.scottejames.aoc2026.day7;

import com.scottejames.aoc2026.util.Point;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public sealed interface Location {
    record At(Point point) implements Location {}
    record Offset(Point delta, String from) implements Location {}
    record Between(String a, String b) implements Location {}



    static Map<String, List<Location>> parseAll(List<String> lines) {
        Map<String, List<Location>> locations = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) continue;
            String[] w = line.split(" ");
            locations.computeIfAbsent(w[0], k -> new ArrayList<>()).add(parse(w));
        }
        return locations;
    }

    static Location parse(String[] w) {
        return switch (w[2]) {
            case "at" -> new At(new Point(w[3]));
            case "between" -> new Between(w[3], w[5]);
            default -> new Offset(new Point(w[2]), w[4]);
        };
    }
}