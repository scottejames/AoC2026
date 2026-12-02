package com.scottejames.aoc2026.day2;

import com.scottejames.aoc2026.util.AbstractDay;

import java.io.IOException;
import java.util.List;

public class DayTwo extends AbstractDay {
    private String program;
    private static final String COLOURS = "roygbv";

    public DayTwo() throws IOException {
        super(2);
        program = getInput().strip();
        //program = "obbvb";
    }

    long distance(String program) {

        int pos = 0;
        long total = 0;

        for (char c : program.toCharArray()) {
            //            do {
            //                pos = (pos + 1) % 6;   // step forward one waypoint
            //                total++;
            //            } while (COLOURS.charAt(pos) != c);
            int target = COLOURS.indexOf(c);
            total += (target - pos + 5) % 6 + 1;
            pos = target;
        }
        return total;
    }

    String rearrange(String program) {
        int[] counts = new int[6];
        for (char c : program.toCharArray()) {
            int i = COLOURS.indexOf(c);
            if (i >= 0) counts[i]++;          // skips the trailing newline
        }

        StringBuilder out = new StringBuilder();
        int pos = 0;
        for (int n = program.strip().length(); n > 0; n--) {
            // Current colour first, then one behind, two behind, ...
            int target = pos;
            for (int k = 0; k < 6; k++) {
                target = (pos - k + 6) % 6;
                if (counts[target] > 0) break;
            }
            out.append(COLOURS.charAt(target));
            counts[target]--;
            pos = target;
        }
        return out.toString();
    }

    long hop(char c) {
        return COLOURS.indexOf(c);
    }

    @Override
    public String solvePart1() {
        return "" + distance(program);
    }

    @Override
    public String solvePart2() {

        System.out.println(rearrange("rybryb"));
        System.out.println(rearrange("vrvbvg"));

        System.out.println(rearrange("groovyyoyo"));

        System.out.println(rearrange("roygbvroygbvroygbv"));

        return "" + distance(rearrange(program));
    }
}
