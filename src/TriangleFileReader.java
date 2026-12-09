import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TriangleFileReader {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        File file = null;
        Scanner fileScanner = null;
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        // 3 attempts to open the file
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter the file name: ");
            String fileName = keyboard.nextLine().trim();
            file = new File(fileName);

            try {
                fileScanner = new Scanner(file);
                break; // File opened successfully
            } catch (FileNotFoundException e) {
                attempts++;
                if (attempts < MAX_ATTEMPTS) {
                    System.out.println("File not found! Please try again (" + (MAX_ATTEMPTS - attempts) + " attempt(s) left).");
                } else {
                    System.out.println("Error: Maximum attempts (3) reached. Program terminating.");
                    keyboard.close();
                    System.exit(1);
                }
            }
        }

        // Read contents, display in console, and calculate perimeter
        try {
            if (!fileScanner.hasNextDouble()) {
                throw new IllegalArgumentException("File does not contain valid numeric data for side 'a'.");
            }
            double a = fileScanner.nextDouble();

            if (!fileScanner.hasNextDouble()) {
                throw new IllegalArgumentException("File is missing valid numeric data for side 'b'.");
            }
            double b = fileScanner.nextDouble();

            if (!fileScanner.hasNextDouble()) {
                throw new IllegalArgumentException("File is missing valid numeric data for side 'c'.");
            }
            double c = fileScanner.nextDouble();

            if (a <= 0 || b <= 0 || c <= 0) {
                throw new IllegalArgumentException("Triangle sides must be positive numbers.");
            }

            System.out.println("File contents: " + a + " " + b + " " + c);
            double perimeter = a + b + c;
            System.out.printf("Perimeter of the triangle: %.2f%n", perimeter);

        } catch (InputMismatchException | IllegalArgumentException e) {
            System.out.println("Error reading triangle data: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            System.exit(1);
        } finally {
            if (fileScanner != null) {
                fileScanner.close();
            }
            keyboard.close();
        }
    }
}