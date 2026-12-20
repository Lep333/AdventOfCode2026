package src;

public class DayTwo {
    static void main(String[] args) {
        RiddleOne();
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
}
