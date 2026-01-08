package year2025;

import utils.InputReader;

public class Day7 {

    public static void main(String[] args) {
//        String[] input = InputReader.getLinesOfFileByParameters(2025, 7, 1);
        String[] input = InputReader.getLinesOfFileByParameters(2025, 7, null);
        AdvancedState[][] map = parseInputToStateMap(input);

        print(map);
        int hitSplitters = 0;
        for (int y = 0; y < map.length - 1; y++) {
            for (int x = 0; x < map[y].length; x++) {
                AdvancedState s = map[y][x];
                if (s.isEmpty()) continue;
                if (s.isSplitter()) continue;
                if (s.isBeam() || s.isStart()) {
                    if (map[y + 1][x].isSplitter()) {
                        hitSplitters++;
                        map[y + 1][x - 1].setState(State.BEAM);
                        map[y + 1][x - 1].addToParticleCounter(s.getParticleCounter());
                        map[y + 1][x + 1].setState(State.BEAM);
                        map[y + 1][x + 1].addToParticleCounter(s.getParticleCounter());
                    } else {
                        map[y + 1][x].setState(State.BEAM);
                        map[y + 1][x].addToParticleCounter(s.getParticleCounter());
                    }
                    continue;
                }
                System.out.println("Unknown State: " + s);

            }
        }
        print(map);

        System.out.println("Day 7 - Part A - hit splitters: " + hitSplitters); // 1678

        long timelines = 0;
        for (int x = 0; x < map[map.length - 1].length; x++) {
            timelines += map[map.length - 1][x].getParticleCounter();
        }
        System.out.println("Day 7 - Part B - timelines: " + timelines); // 357525737893560
    }

    private static AdvancedState[][] parseInputToStateMap(String[] input) {
        AdvancedState[][] map = new AdvancedState[input.length][input[0].length()];
        for (int y = 0; y < input.length; y++) {
            String[] split = input[y].split("");
            for (int x = 0; x < split.length; x++) {
                switch (split[x]) {
                    case ".":
                        map[y][x] = new AdvancedState(State.EMPTY);
                        break;
                    case "S":
                        map[y][x] = new AdvancedState(State.START);
                        map[y][x].addToParticleCounter(1);
                        break;
                    case "|":
                        map[y][x] = new AdvancedState(State.BEAM);
                        break;
                    case "^":
                        map[y][x] = new AdvancedState(State.SPLITTER);
                        break;
                    default:
                        System.out.println("unknown state: " + split[x]);
                }
            }
        }
        return map;
    }

    private static void print(AdvancedState[][] map) {
        for (AdvancedState[] line : map) {
            for (AdvancedState s : line) {
                System.out.print(stateToString(s));
            }
            System.out.println();
        }
    }

    private static String stateToString(AdvancedState advancedState) {
        return stateToString(advancedState.getState());
    }

    private static String stateToString(State s) {
        if (s == State.EMPTY) return ".";
        if (s == State.BEAM) return "|";
        if (s == State.SPLITTER) return "^";
        if (s == State.START) return "S";
        return "?";
    }


    private enum State {EMPTY, START, SPLITTER, BEAM}

    private static class AdvancedState {
        State state;
        long particleCounter = 0;

        public AdvancedState(State state) {
            this.state = state;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public long getParticleCounter() {
            return this.particleCounter;
        }

        public boolean isBeam() {
            return this.state == State.BEAM;
        }

        public boolean isStart() {
            return this.state == State.START;
        }

        public boolean isEmpty() {
            return this.state == State.EMPTY;
        }

        public boolean isSplitter() {
            return this.state == State.SPLITTER;
        }

        public void addToParticleCounter(long add) {
            this.particleCounter += add;
        }

        @Override
        public String toString() {
            return stateToString(this.state) + (this.isBeam() ? "" + this.particleCounter : "");
        }
    }
}
