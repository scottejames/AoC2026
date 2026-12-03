package com.scottejames.aoc2026.day3;

import com.scottejames.aoc2026.util.AbstractDay;
import com.scottejames.aoc2026.util.ArrayHelper;
import com.scottejames.aoc2026.util.Grid;
import com.scottejames.aoc2026.util.Point;

import java.io.IOException;
import java.util.List;

public class DayThree extends AbstractDay {
    private List<String> data;
    Grid<Character> grid = new Grid<>();

    public DayThree() throws IOException {
        super(3);
        data = getListString();

        /* String map = """
                #####
                #####
                #####
                #####
                #####
                """; */
       // data = ArrayHelper.lines(map);
        for (int y = 0; y < data.size(); y++) {
            String line = data.get(y);
            for (int x = 0; x < line.length(); x++) {
                grid.add(new Point(x, y), line.charAt(x));
            }
        }
    }

    // p is the top-left corner (already a tree); a is the side length, b is the amount of tilt
    private boolean isSquare(Grid<Character> grid, Point p, int a, int b) {
        return isTree(grid, p.x + a,     p.y + b)
                && isTree(grid, p.x + a - b, p.y + b + a)
                && isTree(grid, p.x - b,     p.y + a);
    }

    private boolean isTree(Grid<Character> grid, int x, int y) {
        Character c = grid.get(new Point(x, y));
        return c != null && c == '#'; // no trees off grid!
    }


    @Override
    public String solvePart1() {
        long count = 0;

        for (Point p : grid.getAllPointsMatching('#')) {      // every tree is a possible top-left corner
            for (int a = 1; a <= grid.getWidth(); a++) {
                if (isSquare(grid, p, a,0)) {
                    count++;
                }
            }
        }
        return "" + count;
    }

    @Override
    public String solvePart2() {
        long count = 0;

        for (Point p : grid.getAllPointsMatching('#')) {      // every tree is a possible top-left corner
            for (int a = 1; a <= grid.getWidth(); a++) {
                for (int b = 0; b <= grid.getHeight(); b++) {

                    if (isSquare(grid, p, a,b)) {
                        count++;
                    }
                }
            }
        }
        return "" + count;
    }
}
