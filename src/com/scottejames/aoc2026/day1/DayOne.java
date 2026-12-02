package com.scottejames.aoc2026.day1;

import com.scottejames.aoc2026.util.AbstractDay;

import java.util.*;
import java.io.IOException;

public class DayOne extends AbstractDay {
    private List<String> data;
    private Map<Long, Integer> counts;
    private List<Long> ids ;

    public DayOne() throws IOException {
        super(1);
        data = getListString();
        Map<Long, Integer> counts = new HashMap<>();
        for (String s : data) {
            if (s.isBlank()) continue;
            long l = Long.parseLong(s.trim());
            counts.put(l, counts.getOrDefault(l, 0) + 1);
        }
        ids = new ArrayList<>(counts.keySet());

        ids.sort((a, b) -> {
            int byCount = Integer.compare(counts.get(b), counts.get(a)); // most common first
            return byCount != 0 ? byCount : Long.compare(a, b);          // then smaller ID
        });
    }


    @Override
    public String solvePart1() {
        // get first three elements of ids and multiply together
        long result = ids.get(0) *ids.get(1) * ids.get(2);
        return "" + result;
    }

    @Override
    public String solvePart2() {

        int n = ids.size();
        long result = ids.get(n - 1) *ids.get(n - 2) * ids.get(n - 3);


        return "" + result;
    }
}
