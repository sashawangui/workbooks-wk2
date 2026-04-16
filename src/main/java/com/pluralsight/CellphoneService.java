package com.pluralsight;

import java.util.Scanner;

public class CellphoneService {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //instance
        Cellphone userCellphone = new Cellphone();

        // user input prompts
        System.out.println("What is the serial number? ");
        double serialNumber = input.nextDouble();
        input.nextLine();

        System.out.println("What model is the phone? ");
        String model = input.nextLine();

        System.out.println("Who is your carrier? ");
        String carrier = input.nextLine();

        System.out.println("Please enter your phone number: ");
        String phoneNumber = input.nextLine();

        System.out.println("Who is the owner of the phone? ");
        String owner = input.nextLine();


        //setter utilization = reassign from default to input
        userCellphone.setSerialNumber(serialNumber);
        userCellphone.setModel(model);
        userCellphone.setCarrier(carrier);
        userCellphone.setPhoneNumber(phoneNumber);
        userCellphone.setOwner(owner);

        // print out phone information using getters
        System.out.println
                ("\n----------Cell Phone Information----------" +
                "\nSerial Number: " + userCellphone.getSerialNumber() +
                "\nModel        : " + userCellphone.getModel() +
                "\nCarrier      : " + userCellphone.getCarrier()+
                "\nPhone Number : " + userCellphone.getPhoneNumber()+
                "\nOwner        : " + userCellphone.getOwner());


    }
}
