package com.scottejames.aoc2026;

import com.scottejames.aoc2026.day1.DayOne;
import com.scottejames.aoc2026.day2.DayTwo;
import com.scottejames.aoc2026.day3.DayThree;
import com.scottejames.aoc2026.util.AbstractDay;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        AbstractDay day = new DayThree();

        String solnOne = day.solvePart1();
        String solnTwo = day.solvePart2();

        System.out.println("Part 1: " + solnOne);
        System.out.println("Part 2: " + solnTwo);
    }
}
