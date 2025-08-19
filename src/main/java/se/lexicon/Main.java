package se.lexicon;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        // Checked-Exception
//        BufferedReader reader = Files.newBufferedReader(Paths.get("dir/skills.txt"));

//        DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","user","password");

        // Unchecked-Exception
        int[] numbers = {1, 2, 3, 4};
//        System.out.println(numbers[10]);

//        System.out.println("You Entered: " + takeDecimalInput());

//        LocalDate userDate = getDate();
//        System.out.println("You Entered: " + userDate);

//        readTextFile();
//        readImageAndCopy();
//        writeTextToFile();
        writeTextToFileNew();

    }


    public static Double takeDecimalInput() {
        Scanner scanner = new Scanner(System.in);
        Double number = null;

        while (true) {
            try {
                System.out.println("Enter a Number: ");
                number = scanner.nextDouble(); // ⇦ May throw InputMismatchException

                //3,14 5,67

                Double number2 = scanner.nextDouble();
                System.out.println(number2); // 5,67

                break; // Exit loop if valid input is entered

            } catch (InputMismatchException exception) {
                scanner.next(); // Clear the invalid input from the scanner buffer and allow for new input

                exception.printStackTrace(); // Debugging: Prints exception details

                System.out.println("Invalid input! Please enter a valid decimal number!");
            }
        }

        return number;
    }

    public static LocalDate getDate() {
        Scanner scanner = new Scanner(System.in);
        LocalDate date = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");


        while (true) {
            try {

//                scanner.close();
                System.out.print("📅 Enter a date (YYYY-MM-DD): ");
                String input = scanner.nextLine().trim();

                date = LocalDate.parse(input, formatter);

                break; // Exit loop if valid input is entered

            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format! Please enter in YYYY-MM-DD format.");
            } catch (IllegalStateException e) {
                System.out.println("⚠ Scanner was closed. Restarting scanner...");
                break;
            }

        }

        return date;

    }

    public static void readTextFile() {
        // Official documentation: https://docs.oracle.com/javase/8/docs/api/java/nio/file/Files.html
        // https://docs.oracle.com/javase/tutorial/essential/io/path.html

        // What is the difference between absolute path and relative path?
        // Absolute path: A complete path from the root directory to the file.
        // Relative path: A path relative to the current working directory.

            /*
                Absolute Path:
                A complete path from the root directory.
                Specifies the full path to the file or directory.
                Always starts from the root (C:\, /, D:\, etc.).

                Relative Path:
                A path relative to the current working directory.
                Shorter and more flexible than absolute paths.
                Does not start with a root (C:\, /, etc.).

                Use absolute paths when the file location is fixed.
                Use relative paths when working with files in project directories or when portability is needed.
             */
        try {
            BufferedReader reader = Files.newBufferedReader(Paths.get("dir/lastnames.txt"));
            reader.lines()
                    .forEach(s -> System.out.println(s));

            System.out.println("-------------------------------");

            Path path = Paths.get("dir/asdasdasd");
            List<String> allLines = Files.readAllLines(path);
            allLines.forEach(s -> System.out.println(s));

            System.out.println("-------------------------------");

            Stream<String> stream = Files.lines(path);
            stream.forEach(s -> System.out.println(s));

            System.out.println("-------------------------------");
        } catch (NoSuchFileException | InvalidPathException e) {
            System.err.println("Error: File not found or invalid path - " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Error: Permission denied.");
        } catch (IOException e) {
            System.out.println("IOException: Something went wrong while reading the file.");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unexpected Exception: " + e);
        }

        /*
        ✅ When to Use Multi-Catch?
                When different exceptions require the same handling logic.
                When you want to reduce code duplication.
                When the exceptions are not related hierarchically (i.e., one is not a subclass of another).
        🛑 When NOT to Use Multi-Catch?
                If exceptions need different handling logic, use separate catch blocks.
                If exceptions share a superclass, it's better to catch the superclass instead.
         */
    }

    public static void readImageAndCopy(){
        try {
            Path sourcePath = Paths.get("source/java_logo.png");
            Path destinationPath = Paths.get("destination/java_logo.png");
//            Files.copy(sourcePath,destinationPath);
            Files.copy(sourcePath,destinationPath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);

            System.out.println("File copied successfully!");


        } catch (IOException e) {
            System.err.println("IOException: An error occurred while copying the file - " + e.getMessage());
        }
        catch (Exception e){
            System.err.println("Unexpected Exception: " + e.getClass().getSimpleName());
            e.printStackTrace(); // Prints stack trace for debugging
        }

    }


    public static void writeTextToFile(){

        BufferedWriter writer = null;
        Path filePath = Paths.get("dir/skills.txt");

        try {
            writer = Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            writer.append("Spring");
            writer.newLine();

            System.out.println("Data written successfully!");
        } catch (IOException e) {
            // Handle file I/O exceptions (e.g., file not found, write failure)
            e.printStackTrace();
        } finally {
            // A `finally` block is a special block that always executes, regardless of whether an exception occurs or not.
            // It is commonly used for resource cleanup (e.g., closing files, network connections, database connections).

            // ✅ The `finally` block ensures that resources are always released, even if an exception occurs.
            if (writer != null){
                try{
                    writer.close();  // Properly close the writer
                } catch (IOException e) {
                    e.printStackTrace(); // Handle errors while closing the writer
                }
            }
        }


    }

    public static void writeTextToFileNew(){
        Path filePath = Paths.get("dir/skills.txt");

        // In order to make the code cleaner and more readable, we can use the try-with-resources statement.
        try(BufferedWriter writer = Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){

            writer.append("Programing").append("\n");

            System.out.println("Data written successfully!");
        }
        catch (IOException e){

        }


    }


}
