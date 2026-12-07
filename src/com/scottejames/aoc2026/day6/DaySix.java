package com.scottejames.aoc2026.day6;

import com.scottejames.aoc2026.util.AbstractDay;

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
    @Override
    public String solvePart1() {
        Integer middle;
        ArrayList<Integer> corners = new ArrayList<>();
        for (int light : graph.keySet()) {
            if (graph.get(light).size() == 2) {
                corners.add(light);
            }
        }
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
        return "TODO";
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
