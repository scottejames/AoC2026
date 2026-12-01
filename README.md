# Advent of Code 2026

Java 25 + Maven. Open the folder in IntelliJ, and it sets itself up from `pom.xml`.

## Layout

- `src/com/scottejames/aoc2026/Main.java`: runs one day. Change the `new DayOne()` line to pick the day.
- `src/com/scottejames/aoc2026/dayN/`: one class per day (12 days), extending `AbstractDay`. Fill in `solvePart1()` / `solvePart2()`.
- `src/com/scottejames/aoc2026/util/`: helpers (`Grid`, `Point`, `Direction`, `Range`, `Pair`, `ArrayHelper`, `InputFetch`).

## Puzzle input

`AbstractDay` loads the input for its day through `InputFetch`. It first looks in `puzzleData/<day>`, a local cache relative to the working directory. If the input isn't there, it downloads it from adventofcode.com and saves it to the cache. `puzzleData/` is gitignored, because AoC asks that inputs aren't shared.

The download needs your session cookie, `AOC_SESSION`. It's read from:

1. the `AOC_SESSION` environment variable, or
2. `~/.config/aoc2026/.env` (owner-only), as `AOC_SESSION=...`. See `.env.example`.

This is a different AoC account from the one aoc-swarm uses, so it has its own `.env`. The master copy is in 1Password.
