package org.example;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Welcome to the 100 year old calculator, where we take your age and see how many more years you've got till the big ol 100");

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int yearsLeft = 100 - age;
        System.out.println("You've got just: " + yearsLeft + " years to go!");
    }
}
