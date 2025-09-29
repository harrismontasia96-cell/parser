package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner names = new Scanner(System.in);

        System.out.println(" please Enter your name: ");
        System.out.println("first name");
        String firstName = names.nextLine().trim();


        String[] Name = firstName.split(" ");


        System.out.println(" please Enter last Name: ");
        System.out.println("last name");
        String lastName = names.nextLine().trim();


        String[] lastname = lastName.split(" ");






    }
}
