package year2026;

import utils.InputReader;

public class Day3 {

    public static void main(String[] args) {
        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, null);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 1);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 2);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 3);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 4);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 5);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 3, 6);

        boolean[][] forrestMap = parseInputToForrestMap(input);
        printMap(forrestMap);

        int squares = countSquares(forrestMap);
        System.out.println("Day 3 - Part A - Squares: " + squares); // 273

        int squaresWithRotation = countRotatedSquares(forrestMap);
        System.out.println("Day 3 - Part B - Rotated Squares: " + squaresWithRotation); // 972

    }

    private static boolean[][] parseInputToForrestMap(String[] input) {
        int y = input.length;
        int x = input[0].length();

        boolean[][] map = new boolean[y][x];

        for (int i = 0; i < y; i++) {
            for (int j = 0; j < x; j++) {
                map[i][j] = '#' == input[i].charAt(j);
            }
        }
        return map;
    }

    private static void printMap(boolean[][] map) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j] ? "#" : ".");
            }
            System.out.println();
        }
    }


    private static int countSquares(boolean[][] map) {
        int squares = 0;
        for (int i = 0; i < map.length - 1; i++) {
            for (int j = 0; j < map[i].length - 1; j++) {
                int maxSteps = Math.min((map.length - 1 - i), (map[i].length - 1 - j));
                for (int s = 1; s <= maxSteps; s++) {
                    if (isSquare(map, i, j, s)) {
                        squares++;
                    }
                }

            }
        }
        return squares;
    }

    private static boolean isSquare(boolean[][] map, int y, int x, int steps) {
        boolean topLeft = map[y][x];
        boolean topRight = map[y][x + steps];
        boolean bottomLeft = map[y + steps][x];
        boolean bottomRight = map[y + steps][x + steps];

        return topLeft && topRight && bottomLeft && bottomRight;
    }

    private static int countRotatedSquares(boolean[][] map) {
        System.out.println(map.length + " / " + map[0].length);

        int squares = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length ; j++) {
                int maxStepsAndRotation = Math.max((map.length - i), (map[i].length - j));
                for (int s = 1; s <= maxStepsAndRotation; s++) {
                    for (int r = 0; r <= maxStepsAndRotation; r++)
                        if (isRotatedSquare(map, i, j, s, r)) {
                            squares++;
                            System.out.println("y " + i + " x " + j + " s " + s + " r " + r);
                        }
                }

            }
        }
        return squares;
    }

    private static boolean isRotatedSquare(boolean[][] map, int y, int x, int steps, int rotation) {

//        System.out.println("y " + y + " x " + x + " s " + steps + " r " + rotation);

        int topRightY = y + rotation;
        if (topRightY >= map.length) return false;
        int topRightX = x + steps;
        if (topRightX >= map[topRightY].length) return false;

        int bottomRightY = y + rotation + steps;
        if (bottomRightY >= map.length) return false;
        int bottomRightX = x + steps - rotation;
        if (bottomRightX < 0) return false;

        int bottomLeftY = y + steps;
        if (bottomLeftY >= map.length) return false;
        int bottomLeftX = x - rotation;
        if (bottomLeftX < 0) return false;

        boolean topLeft = map[y][x];
        boolean topRight = map[topRightY][topRightX];
        boolean bottomRight = map[bottomRightY][bottomRightX];
        boolean bottomLeft = map[bottomLeftY][bottomLeftX];

        return topLeft && topRight && bottomLeft && bottomRight;
    }

}
