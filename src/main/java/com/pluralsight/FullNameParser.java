package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner names = new Scanner(System.in);

        System.out.println(" please Enter your full name: ");
        System.out.println("first Name");
        String fullName = names.nextLine().trim();

        String[] Name = fullName.split(" ");
        System.out.println(" please Enter last Name: ");
        System.out.println("last Name");

        String lastName = names.nextLine().trim();

        String[] lastname = lastName.split(" ");
        System.out.print("firstname" + lastname);












    }
}
