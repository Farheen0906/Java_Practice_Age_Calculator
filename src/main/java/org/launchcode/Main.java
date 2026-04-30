package org.launchcode;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //create a Scanner Object to read input from a user
        Scanner scanner = new Scanner(System.in);
        // Prompt the user to enter the age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        // Calculating the years left
        int yearsLeft = 100 - age;
        // Displaying the result
        System.out.println( yearsLeft + " years until you turn 100!!!!!");
        //releasing resources occupied by a Scanner object
        scanner.close();
    }
}