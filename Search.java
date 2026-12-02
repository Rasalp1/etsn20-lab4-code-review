import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        boolean ignoreCase = args.length > 0 && args[0].equals("-i");
        int patternIndex = ignoreCase ? 1 : 0;
        if (args.length < patternIndex + 2) {
            System.out.println("Usage: java Search [-i] <pattern> <file>");
            return;
        }

        String pattern = args[patternIndex];
        String fileName = args[patternIndex + 1];

        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (ignoreCase) {
                    if (line.toLowerCase().contains(pattern.toLowerCase())) {
                        System.out.println(line);
                    }
                } else if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }
}
