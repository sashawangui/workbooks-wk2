package com.pluralsight;
import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String firstName = input.nextLine().strip();

        System.out.print("Enter your middle name: ");
        String middleName = input.nextLine().strip();

        System.out.print("Enter your last name: ");
        String lastName = input.nextLine().strip();

        System.out.print("Suffix: ");
        String suffix = input.nextLine().strip();


    // put the name together
        StringBuilder fullName = new StringBuilder();

        fullName.append(firstName);

        if (!middleName.isBlank()){
            fullName.append(" " + middleName);
        }

        fullName.append(" " + lastName);

        if(!suffix.isBlank()){
            fullName.append(", " + suffix);
        }

        System.out.print("Your full name is " + fullName.toString());

    }
}
