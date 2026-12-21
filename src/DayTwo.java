package src;

import java.util.Arrays;

public class DayTwo {
    static void main(String[] args) {
        RiddleOne();
        RiddleTwo();
    }
    static public void RiddleOne() {
        String input = new InputLoader().LoadInput("input/2.txt").get(0);
        char currentPosition = 'r';
        int distance = 0;
        for (int i=0; i<input.length(); i++) {
            char currentChar = input.charAt(i);
            distance += getDistance(currentPosition, currentChar);
            currentPosition = currentChar;
        }
        System.out.println("Part One: " + distance);
    }
    public static void RiddleTwo() {
        String input = new InputLoader().LoadInput("input/2.txt").get(0);
        String longDistance = buildLongestDistanceString(input);
        char currentPosition = 'r';
        int distance = 0;
        for (int i=0; i<longDistance.length(); i++) {
            char currentChar = longDistance.charAt(i);
            distance += getDistance(currentPosition, currentChar);
            currentPosition = currentChar;
        }
        System.out.println("Part Two: " + distance);
    }
    static public int getDistance(char startAt, char targetAt) {
        String sequence = "roygbvroygbv";
        Integer start = null;
        int distance = 0;
        for (int i = 0; i < sequence.length(); i++) {
            char currSequenceChar = sequence.charAt(i);
            if ((targetAt == currSequenceChar) && (start != null)) {
                distance = i - start;
                break;
            }
            if (startAt == currSequenceChar) {
                start = i;
            }
        }
        return distance;
    }
    public static String buildLongestDistanceString(String startString) {
        String[] result = new String[6];
        Arrays.fill(result, "");
        for (int i = 0; i<startString.length(); i++) {
            switch (startString.charAt(i)) {
                case 'r':
                    result[0] += "r"; 
                    break;
                case 'v':
                    result[1] += "v";
                    break;
                case 'b':
                    result[2] += "b";
                    break;
                case 'g':
                    result[3] += "g";
                    break;
                case 'y':
                    result[4] += "y";
                    break;
                case 'o':
                    result[5] += "o";
                    break;
                default:
                    break;
            }
        }
        return String.join("", result);
    }
}
