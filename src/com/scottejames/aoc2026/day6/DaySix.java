package com.scottejames.aoc2026.day6;

import com.scottejames.aoc2026.util.AbstractDay;
import com.scottejames.aoc2026.util.Point;

import java.io.IOException;
import java.util.*;

public class DaySix extends AbstractDay {
    private final Map<Integer, Set<Integer>> graph;
    private List<String> data;
    private static final String SAMPLE = """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
        """;
    public DaySix() throws IOException {
        super(6);
        data = getListString();

//         data = SAMPLE.lines().toList();

         graph = parse(data);
//         printGraph(graph);

    }
    Map<Integer, Set<Integer>> parse(List<String> lines) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) continue;
            String[] parts = line.split("-");
            int light = Integer.parseInt(parts[0]);
            for (String s : parts[1].split(",")) {
                int other = Integer.parseInt(s);
                graph.computeIfAbsent(light, k -> new HashSet<>()).add(other);
                graph.computeIfAbsent(other, k -> new HashSet<>()).add(light);

            }
        }
        return graph;
    }
    List<Integer> findCorners(){
        ArrayList<Integer> corners = new ArrayList<>();
        for (int light : graph.keySet()) {
            if (graph.get(light).size() == 2) {
                corners.add(light);
            }
        }
        return corners;
    }

    Map<Integer, Integer> distancesMap(int start, Map<Integer, Set<Integer>> graph) {
        Map<Integer, Integer> distances = new HashMap<>();
        distances.put(start, 0);
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int light = queue.remove();
            for (int next : graph.get(light)) {
                if (!distances.containsKey(next)) {
                    distances.put(next, distances.get(light) + 1);
                    queue.add(next);
                }
            }
        }
        return distances;
    }
    Map<Integer, Point> coordinates(int a, int b) {
        var fromA = distancesMap(a, graph);
        var fromB = distancesMap(b, graph);
        int side = fromA.get(b);

        Map<Integer, Point> points = new HashMap<>();
        for (int light : graph.keySet()) {
            int dA = fromA.get(light);
            int dB = fromB.get(light);
            int x = (dA - dB + side) / 2;
            int y = (dA + dB - side) / 2;
            points.put(light, new Point(x, y));
        }
        return points;
    }
    @Override
    public String solvePart1() {
        var corners = findCorners();

        System.out.println("Corners : " + corners);
        var distances =  new ArrayList<Map<Integer, Integer>>();
        for (Integer l : corners){
            distances.add(distancesMap(l,graph));
        }

        for (Integer l :graph.keySet()){
            Set<Integer> distanceList = new HashSet<>();
            for (var d : distances){
                distanceList.add(d.get(l));
            }
            if (distanceList.size() == 1) {
                return "" + l;
            }
        }
        return "No Middle Found";
    }

    @Override
    public String solvePart2() {
        var corners = findCorners();
        int side = (int) Math.sqrt(graph.size()) - 1;

        for (int a : corners) {
            var fromA = distancesMap(a, graph);
            for (int b : corners) {
                if (fromA.get(b) != side) continue;   // not neighbouring corners

                var points = coordinates(a, b);
                Point shift = new Point(47, 30).subtract(points.get(1));

                if (points.get(2).add(shift).equals(new Point(29, 59))
                        && points.get(3).add(shift).equals(new Point(56, 35))) {
                    Point answer = points.get(2026).add(shift);
                    return answer.x + "," + answer.y;
                }
            }
        }
        throw new IllegalStateException("No orientation fits");
    }

    static void printGraph(Map<Integer, Set<Integer>> graph) {
        Map<Integer, List<Integer>> byCount = new TreeMap<>();
        for (int light : new TreeSet<>(graph.keySet())) {
            byCount.computeIfAbsent(graph.get(light).size(), k -> new ArrayList<>()).add(light);
        }

        System.out.printf("%d lights, grid side %.1f%n", graph.size(), Math.sqrt(graph.size()));

        byCount.forEach((count, lights) -> {
            String type = switch (count) {
                case 2 -> "corners";
                case 3 -> "edges";
                case 4 -> "interior";
                default -> "UNEXPECTED";
            };
            System.out.printf("%n%s (%d connections): %d lights%n", type, count, lights.size());
            for (int light : lights) {
                System.out.printf("%6d -> %s%n", light, new TreeSet<>(graph.get(light)));
            }
        });
    }
}
