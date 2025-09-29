package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String firstName;
        String lastName;
        String middleName;
        String suffix;

        System.out.print("Enter your first name (replace spaces with dashes(-))");
        firstName = scanner.nextLine().trim();


        System.out.print("Enter your last name (replace spaces with dashes(-))");
        lastName = scanner.nextLine().trim();

        System.out.print("Enter your middle name (replace spaces with dashes(-))");
        middleName = scanner.nextLine().trim();

        System.out.print("Enter your suffix ");
        suffix = scanner.nextLine().trim();
        if (!middleName.isEmpty()){
            middleName = " " + middleName;
        }
        if (!lastName.isEmpty()){
            lastName = " " + lastName;
        }
        if (!suffix.isEmpty()){
            suffix = ", " + suffix;
        }

        System.out.println(firstName + middleName + lastName + suffix);

        scanner.close();
    }
}
