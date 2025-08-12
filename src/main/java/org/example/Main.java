package org.example;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for their age
        System.out.println("Please enter your age: ");
        int age = scanner.nextInt();

        // Calculate how many years until user is 100
        int yearsTo100 = 100 - age;

        // Return calculation to user
        System.out.println("You will be 100 in " + yearsTo100 + " years.");
    }
}