package src;
import java.util.ArrayList;
import java.util.HashMap;

public class DayOne {
    public static void main(String[] args) {
        RiddleOne();
        RiddleTwo();
    }
    public static void RiddleOne() {
        ArrayList<String> input = new InputLoader().LoadInput("input/1.txt");
        HashMap<String, Integer> map = buildOccurenceHashMap(input);
        ArrayList<Integer> topIds = findIdsWithMostOccurences(map);
        int prod = topIds.get(0) * topIds.get(1) * topIds.get(2);

        System.out.println("Product of most Ids: " + String.valueOf(prod));
    }
    private static HashMap<String, Integer> buildOccurenceHashMap(ArrayList<String> input) {
        HashMap<String, Integer> map = new HashMap<>();
        int maxTimesOccured = 0;
        for (int i = 0; i < input.size(); i++) {
            Integer timesOccured = map.get(input.get(i));
            if (timesOccured == null) {
                timesOccured = 0;
            }
            if (timesOccured > maxTimesOccured) {
                maxTimesOccured = timesOccured;
            }
            map.put(input.get(i), timesOccured + 1);
        }
        return map;
    }
    private static ArrayList<Integer> findIdsWithMostOccurences(HashMap<String,Integer> map) {
        int noOfIdsToFind = 3;
        ArrayList<Integer> topIds = new ArrayList<>();
        for (int occurences = map.size(); occurences > 0; occurences--) {
            if (topIds.size() == noOfIdsToFind) {
                break;
            }
            for (String i: map.keySet()) {
                if (map.get(i) == occurences) {
                    topIds.add(Integer.decode(i));
                }
            }
        }
        return topIds;
    }
    public static void RiddleTwo() {
        ArrayList<String> input = new InputLoader().LoadInput("input/1.txt");
        HashMap<String, Integer> map = buildOccurenceHashMap(input);
        ArrayList<Integer> topIds = findIdsWithLeastOccurences(map);
        int prod = topIds.get(0) * topIds.get(1) * topIds.get(2);

        System.out.println("Product of least Ids: " + String.valueOf(prod));
    }
    private static ArrayList<Integer> findIdsWithLeastOccurences(HashMap<String,Integer> map) {
        int noOfIdsToFind = 3;
        ArrayList<Integer> bottomIds = new ArrayList<>();
        for (int occurences = 1; occurences < map.size(); occurences++) {
            if (bottomIds.size() == noOfIdsToFind) {
                break;
            }
            for (String i: map.keySet()) {
                if (map.get(i) == occurences) {
                    bottomIds.add(Integer.decode(i));
                }
            }
        }
        return bottomIds;
    }
}
