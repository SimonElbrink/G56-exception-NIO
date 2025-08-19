package se.lexicon;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {

        // Checked-Exception
//        BufferedReader reader = Files.newBufferedReader(Paths.get("dir/skills.txt"));

//        DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","user","password");

        // Unchecked-Exception
        int[] numbers = {1,2,3,4};
        System.out.println(numbers[10]);

    }
}
