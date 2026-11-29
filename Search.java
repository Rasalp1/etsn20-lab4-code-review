import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        if (args.length < 3 || !args[0].equals("search")) {
            System.out.println("Usage: search [-i] <pattern> <file>");
            return;
        }

        boolean ignoreCase = args[1].equals("-i");
        String pattern = ignoreCase ? args[2] : args[1];
        String fileName = ignoreCase ? args[3] : args[2];

        try {
            Scanner fileScanner = new Scanner(new File(fileName));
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
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }
}
