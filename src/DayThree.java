package src;

import java.util.ArrayList;

public class DayThree {
    public static void main(String[] args) {
        RiddleOne();
        RiddleTwo();
    }
    public static void RiddleOne() {
        ArrayList<String> input = new InputLoader().LoadInput("input/3.txt");
        int squares = 0;
        for (int row = 0; row<input.size(); row++) {
            String currentRow = input.get(row);
            for (int col = 0; col<currentRow.length(); col++) {
                if (input.get(row).charAt(col) == '#') {
                    squares += findSquares(input, col, row, currentRow, false);
                }
            }
        }
        System.out.println("PartOne: " + squares);
    }
    public static void RiddleTwo() {
        ArrayList<String> input = new InputLoader().LoadInput("input/3.txt");
        int squares = 0;
        for (int row = 0; row<input.size(); row++) {
            String currentRow = input.get(row);
            for (int col = 0; col<currentRow.length(); col++) {
                if (input.get(row).charAt(col) == '#') {
                    squares += findSquares(input, col, row, currentRow, true);
                }
            }
        }
        System.out.println("PartTwo: " + squares);
    }
    public static int findSquares(ArrayList<String> input, int col, int row,
        String currentRow, boolean includeRotatedSquares) {
        int squares = 0;
        for (int searchingCol = col + 1; searchingCol<currentRow.length(); searchingCol++) {
            if (currentRow.charAt(searchingCol) == '#') {
                int distance = searchingCol - col;
                boolean foundSquare = treeAtCoordinate(input, row + distance, col) 
                    && treeAtCoordinate(input, row + distance, searchingCol);
                if (foundSquare) {
                    squares++;
                };
            }
            if (includeRotatedSquares) {
                for (int searchingRow = row + 1; searchingRow<input.size(); searchingRow++) {
                    String searchingRowString = input.get(searchingRow);  
                    if (searchingRowString.charAt(searchingCol) == '#') {
                        int distanceHorizontal = searchingCol - col;
                        int distanceVertical = searchingRow - row;
                        boolean foundSquare = treeAtCoordinate(input, row + distanceHorizontal, col - distanceVertical) 
                            && treeAtCoordinate(input, searchingRow + distanceHorizontal, searchingCol - distanceVertical);
                        if (foundSquare) {
                            squares++;
                        };
                    }
                }
            }
        }
        return squares;
    }
    public static boolean treeAtCoordinate(ArrayList<String> input, int x, int y) {
        if (x >= input.size() || y > input.get(x).length() || x < 0 || y < 0) return false;
        return input.get(x).charAt(y) == '#';
    }
}
