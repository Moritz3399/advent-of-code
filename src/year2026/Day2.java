package year2026;

import utils.InputReader;

import java.util.HashMap;

public class Day2 {

    public static void main(String[] args) {
        String[] input = InputReader.getLinesOfFileByParameters(2026, 2, null);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 2, 1);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 2, 2);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 2, 3);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 2, 4);
//        String[] input = new String[]{"rybryb"};
//        String[] input = new String[]{"vrvbvg"};
//        String[] input = new String[]{"groovyyoyo"};
//        String[] input = new String[]{"roygbvroygbvroygbv"};

        String program = input[0];
        System.out.println(program);

        int traveledDistance = runProgram(program);
        System.out.println("Day 2 - Part A - distance: " + traveledDistance); // 3798

        String updatedProgram = changeProgram(program);
        System.out.println(updatedProgram);
        int maximizedDistance = runProgram(updatedProgram);
        System.out.println("Day 2 - Part B - distance: " + maximizedDistance); // 6313

    }

    private static int getWayPointIndex(char waypoint) {
        switch (waypoint) {
            case 'r':
                return 0;
            case 'o':
                return 1;
            case 'y':
                return 2;
            case 'g':
                return 3;
            case 'b':
                return 4;
            case 'v':
                return 5;
        }
        throw new IllegalArgumentException("Unknown waypoint: " + waypoint);
    }

    private static int runProgram(String program) {
        int currentWayPoint = 0; // start with red
        int traveledDistance = 0;
        for (char w : program.toCharArray()) {
            int newIndex = getWayPointIndex(w);
            int steps = 0;
            if (currentWayPoint < newIndex) {
                steps = newIndex - currentWayPoint;
            } else {
                steps = (6 - currentWayPoint) + newIndex;
            }
            traveledDistance += steps;
            currentWayPoint = newIndex;
        }
        return traveledDistance;
    }

    private static String changeProgram(String program) {

        HashMap<Character, Integer> characterCount = new HashMap<>();
        for (char c : program.toCharArray()) {
            Integer cnt = characterCount.getOrDefault(c, 0);
            characterCount.put(c, cnt + 1);
        }
        return
                "r".repeat(characterCount.getOrDefault('r', 0))
                        + "v".repeat(characterCount.getOrDefault('v', 0))
                        + "b".repeat(characterCount.getOrDefault('b', 0))
                        + "g".repeat(characterCount.getOrDefault('g', 0))
                        + "y".repeat(characterCount.getOrDefault('y', 0))
                        + "o".repeat(characterCount.getOrDefault('o', 0));

    }
}
