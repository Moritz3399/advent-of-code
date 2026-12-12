package year2026;

import utils.InputReader;

import java.util.*;

public class Day1 {


    public static void main(String[] args) {

        String[] input = InputReader.getLinesOfFileByParameters(2026, 1, null);
//        String[] input = InputReader.getLinesOfFileByParameters(2026, 1, 1);
        HashMap<Integer, Integer> aggregatedIds = aggregateIds(input);

        long partA = multiplyIdsOfMostCommonItems(aggregatedIds, 3);
        System.out.println("Day 1 Part A: " + partA); // 100387260

        long partB = multiplyIdsOfLeastCommonItems(aggregatedIds, 3);
        System.out.println("Day 1 Part B: " + partB); // 259561484


    }

    private static HashMap<Integer, Integer> aggregateIds(String[] input) {
        HashMap<Integer, Integer> ids = new HashMap<>();

        Arrays.stream(input).mapToInt(Integer::parseInt).forEach(x -> {
            Integer c = ids.getOrDefault(x, 0);
            c++;
            ids.put(x, c);
        });

        return ids;
    }

    private static Long multiplyIdsOfMostCommonItems(HashMap<Integer, Integer> map, int howMany){

        ArrayList<Map.Entry<Integer, Integer>> sortedByValues = new ArrayList<>(map.entrySet());
        sortedByValues.sort(Comparator.comparingInt(Map.Entry::getValue));

        long result = 1L;
        int listSize = sortedByValues.size();
        for(int i = 0; i< howMany; i++){
            Map.Entry<Integer, Integer> e = sortedByValues.get(listSize - 1 - i);
            System.out.println(i + ": " + e.getKey() + " " + e.getValue());
            result = result * e.getKey();
        }

        return result;
    }
    private static Long multiplyIdsOfLeastCommonItems(HashMap<Integer, Integer> map, int howMany){

        ArrayList<Map.Entry<Integer, Integer>> sortedByValues = new ArrayList<>(map.entrySet());
        sortedByValues.sort(Comparator.comparingInt(Map.Entry::getValue));

        long result = 1L;
        for(int i = 0; i< howMany; i++){
            Map.Entry<Integer, Integer> e = sortedByValues.get(i);
            System.out.println(i + ": " + e.getKey() + " " + e.getValue());
            result = result * e.getKey();
        }

        return result;
    }


}
