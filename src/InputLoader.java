package src;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class InputLoader {
    public ArrayList<String> LoadInput(String pathToInputFile) {
        ArrayList<String> input = new ArrayList<String>();
        File inputFile = new File(pathToInputFile);
        try (Scanner scanner = new Scanner(inputFile)) {
            while (scanner.hasNextLine()) {
                input.add(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error file not found!");
        }
        return input;
    }
}