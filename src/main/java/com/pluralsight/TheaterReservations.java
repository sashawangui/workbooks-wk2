package com.pluralsight;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class TheaterReservations {
    public static String formatName(String fullName) {
        String[] individualNames = fullName.strip().split(" ");
        String firstName = individualNames[0];

        String lastName = " ";
        for (int i = 1; i < individualNames.length; i++) {
            lastName += individualNames[i] + " ";
        }
        lastName = lastName.strip();
        return lastName + ", " + firstName;
    }


    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your full name: ");
        String fullName = input.nextLine();

        System.out.println("What is the date of the show you would like to reserve?(MM/dd/yyyy) ");
        String date = input.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate formattedDate = LocalDate.parse(date, formatter);

        System.out.println("How many tickets do you need? ");
        Integer ticketNum = input.nextInt();
        String ticketString = " ";

        if (ticketNum > 1){
            ticketString = " tickets";
        }else{
            ticketString = " ticket";
        }

        System.out.println(ticketNum + ticketString + " reserved for " + formattedDate + " under " + formatName(fullName));

    }
}
