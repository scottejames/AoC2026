package com.scottejames.aoc2026.day5;

import com.scottejames.aoc2026.util.AbstractDay;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DayFive extends AbstractDay {
    private String data;
    List<Button> buttons;

    public DayFive() throws IOException {
        super(5);
        data = getInput();
       // data = "[9] [*9] [/2] [1->9] [oct] [bksp]\n";
        buttons = Button.parseAll(data);
        System.out.println(buttons);
    }
    Set<Long> reachable(List<Button> buttons, int maxPresses, long maxValue) {
        Set<Long> seen = new HashSet<>(Set.of(0L));
        Set<Long> current = Set.of(0L);
        for (int i = 0; i < maxPresses && !current.isEmpty(); i++) {
            Set<Long> next = new HashSet<>();
            for (long value : current) {
                for (Button button : buttons) {
                    long result = Button.press(value, button);
                    if (result <= maxValue && seen.add(result)) {
                        next.add(result);
                    }
                }
            }
            current = next;
        }
        return seen;
    }

    @Override
    public String solvePart1() {
        long sum = reachable(buttons, 3, Long.MAX_VALUE).stream().mapToLong(Long::longValue).sum();

        return "" + sum;
    }

    @Override
    public String solvePart2() {
        long sum = reachable(buttons, Integer.MAX_VALUE, 9999).stream().mapToLong(Long::longValue).sum();

        return "" + sum;
    }
}
