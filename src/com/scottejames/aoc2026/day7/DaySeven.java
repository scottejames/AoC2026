package com.scottejames.aoc2026.day7;

import com.scottejames.aoc2026.util.AbstractDay;
import com.scottejames.aoc2026.util.Point;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class
DaySeven extends AbstractDay {
    private List<String> data;
    private Map<String, List<Location>> locations;
    private static final String SAMPLE = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """;
    public DaySeven() throws IOException {
        super(7);
        data = getListString();
//        data =  SAMPLE.lines().toList();
        locations = Location.parseAll(data);
     //i h   locations.forEach((name, location) -> System.out.println(name + " = " + location));
    }
    private Point locate(String name) {
        Location location = locations.get(name).getFirst();

        if (location instanceof Location.At(Point point)) {
            return point;
        }

        if (location instanceof Location.Offset(Point delta, String from)) {
            Point point= locate(from);
            return point.add(delta);
        }

        if (location instanceof Location.Between(String x, String y)) {
            Point a = locate(x);
            Point b = locate(y);
            return new Point((a.x + b.x) / 2, (a.y + b.y) / 2);
        }

        throw new IllegalStateException("Unknown location: " + name);
    }
    // Part two

    private final Map<String, Spot> spots = new HashMap<>();

    private Spot spot(String name) {
        return spots.computeIfAbsent(name, k -> new Spot());
    }


    private double nudge(String name, Location clue) {
        Spot me = spot(name);
        double dx, dy;

        switch (clue) {
            case Location.At at -> {
                dx = at.point().x - me.x;
                dy = at.point().y - me.y;
                me.move(dx, dy);
            }
            case Location.Offset o -> {
                Spot from = spot(o.from());
                dx = from.x + o.delta().x - me.x;
                dy = from.y + o.delta().y - me.y;
                me.move(dx / 2, dy / 2);
                from.move(-dx / 2, -dy / 2);
            }
            case Location.Between b -> {
                Spot p = spot(b.a());
                Spot q = spot(b.b());
                dx = (p.x + q.x) / 2 - me.x;
                dy = (p.y + q.y) / 2 - me.y;
                me.move(dx * 2 / 3, dy * 2 / 3);
                p.move(-dx / 3, -dy / 3);
                q.move(-dx / 3, -dy / 3);
            }
        }
        return Math.max(Math.abs(dx), Math.abs(dy));
    }
    @Override
    public String solvePart1() {

        Point p = locate("SHOVEL");
        return "" + p.x + ", " + p.y;
    }

    @Override
    public String solvePart2() {
        double worst;
        do {
            worst = 0;
            for (String name : locations.keySet()) {
                for (Location clue : locations.get(name)) {
                    worst = Math.max(worst, nudge(name, clue));
                }
            }
        } while (worst > 0.000001);

        Spot x = spot("X");
        return Math.round(x.x) + "," + Math.round(x.y);


    }
}
