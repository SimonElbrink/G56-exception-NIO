package se.lexicon;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.DriverManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Checked-Exception
//        BufferedReader reader = Files.newBufferedReader(Paths.get("dir/skills.txt"));

//        DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","user","password");

        // Unchecked-Exception
        int[] numbers = {1,2,3,4};
//        System.out.println(numbers[10]);

//        System.out.println("You Entered: " + takeDecimalInput());

        LocalDate userDate = getDate();
        System.out.println("You Entered: " + userDate);

    }


    public static Double takeDecimalInput(){
        Scanner scanner  = new Scanner(System.in);
        Double number = null;

        while (true){
            try{
                System.out.println("Enter a Number: ");
                number = scanner.nextDouble(); // ⇦ May throw InputMismatchException

                //3,14 5,67

                Double number2 = scanner.nextDouble();
                System.out.println(number2); // 5,67

                break; // Exit loop if valid input is entered

            }catch (InputMismatchException exception){
                scanner.next(); // Clear the invalid input from the scanner buffer and allow for new input

                exception.printStackTrace(); // Debugging: Prints exception details

                System.out.println("Invalid input! Please enter a valid decimal number!");
            }
        }

        return number;
    }




    public static LocalDate getDate(){
        Scanner scanner  = new Scanner(System.in);
        LocalDate date = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");


        while(true) {
            try{

//                scanner.close();
                System.out.print("📅 Enter a date (YYYY-MM-DD): ");
                String input = scanner.nextLine().trim();

                date = LocalDate.parse(input, formatter);

                break; // Exit loop if valid input is entered

            }catch (DateTimeParseException e){
                System.out.println("❌ Invalid date format! Please enter in YYYY-MM-DD format.");
            }catch (IllegalStateException e){
                System.out.println("⚠ Scanner was closed. Restarting scanner...");
                break;
            }

        }

        return date;

    }




}
