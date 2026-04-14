package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String fullName = input.nextLine().strip();

        String[] individualNames = fullName.split(" ");

        String firstName = individualNames[0];
        String lastName = individualNames[individualNames.length - 1];

        // if they have two middle names; check between first and last index
        StringBuilder middleNames = new StringBuilder();
         for (int i= 1;  i <individualNames.length - 1; i++){
           if (i > 1){
               middleNames.append(" ");
           }
           middleNames.append(individualNames[i]);
        }


        System.out.println("First Name: " + firstName);

         //check if the middle name variable is empty
        if (!middleNames.isEmpty()) {
            System.out.println("Middle Name: " + middleNames);
        } else{
            System.out.println("Middle Name: (none)");
        }

        System.out.println("Last Name: " + lastName);


    }
}
