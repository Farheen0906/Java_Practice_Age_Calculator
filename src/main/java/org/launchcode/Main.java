package org.launchcode;


import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        String ageEntered = scanner.nextLine();
        System.out.println("Age " + ageEntered );
        int ageLeft=(100-Integer.parseInt(ageEntered));
        System.out.println("Years left until you turn 100!!!!!!" + ageLeft );

        }
    }