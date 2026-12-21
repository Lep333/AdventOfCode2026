package src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class DayFour {
    public static void main(String[] args) {
        RiddleOne();
        RiddleTwo();
    }
    public static void RiddleOne() {
        ArrayList<String> input = new InputLoader().LoadInput("input/4.txt");
        int instructions = 0;
        for (String sequence: input) {
            ArrayList<String> sequencesWithoutPlaceholder = createAllSequences(sequence);
            Integer minInstructions = null;
            for (String seq: sequencesWithoutPlaceholder) {
                Integer seqInsturctions = calculateInstructions(seq);
                if (minInstructions==null||seqInsturctions<minInstructions) {
                    minInstructions = seqInsturctions;
                }
            }
            instructions += minInstructions;
        }
        System.out.println("PartOne: " + instructions);
    }
    public static void RiddleTwo() {
        ArrayList<String> input = new InputLoader().LoadInput("input/4.txt");
        String longBarcode = String.join("", input);
        int instructions = getMinInstructions(longBarcode);
        System.out.println("PartTwo: " + instructions);
    }
    public static ArrayList<String> createAllSequences(String input) {
        char[] charsArray = input.toCharArray();
        ArrayList<String> sequences = new ArrayList<String>();
        Set<Character> chars = new HashSet<Character>();
        for (char c: charsArray) {
            if (c!='?') chars.add((Character) c);
        }
        if (chars.isEmpty()) {
            chars.add('r');
        }
        sequences.add("");
        for (char c: charsArray) {
            ArrayList<String> newSequences = new ArrayList<String>();
            while (!sequences.isEmpty()) {
                String seq = sequences.remove(0);
                if (c=='?') {
                    for (char possibleChars: chars) {
                        newSequences.add(seq + possibleChars);
                    }
                } else {
                    newSequences.add(seq + c);
                }
            }
            sequences = newSequences;
        }
        return sequences;
    }
    public static int calculateInstructions(String sequence) {
        Integer instructions = sequence.length();
        for (int i = 1; i<sequence.length(); i++) {
            String subsequence = sequence.substring(0, i);
            String scaledSeq = subsequence.repeat(
                Math.ceilDiv(sequence.length(), subsequence.length())
            );
            scaledSeq = scaledSeq.substring(0, sequence.length());
            if (scaledSeq.equals(sequence)) {
                instructions = i;
                break;
            }
        }
        return instructions;
    } 
    public static int getMinInstructions(String input) {
        int instructions = input.length();
        for (int i = 1; i<input.length(); i++) {
            if (subsequenceOfLengthI(input, i)) return i;
        }
        return instructions;
    }
    public static boolean subsequenceOfLengthI(String input, int i) {
        String subst = input.substring(0, i);
        int scalingFac = Math.ceilDiv(input.length(), subst.length());
        String scaledSeq = subst.repeat(scalingFac);
        for (int x = 0; x<input.length(); x++) {
            if (scaledSeq.charAt(x) == '?' && input.charAt(x) != '?') {
                char[] test = subst.toCharArray();
                test[x % i]=input.charAt(x);
                scaledSeq = new String(test).repeat(scalingFac);
            }
            if (scaledSeq.charAt(x) != input.charAt(x) && input.charAt(x) != '?') {
                return false;
            }
        }
        return true;
    }
}
