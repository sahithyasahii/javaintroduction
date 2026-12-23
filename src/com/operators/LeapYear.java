package com.operators;

import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter year:");
        int year = sc.nextInt();

        if(year % 4 == 0) {

            System.out.println("Divisible by 4");

            if(year % 100 == 0) {

                System.out.println("Divisible by 100");

                if(year % 400 == 0) {
                    System.out.println("Leap Year");
                }
                else {
                    System.out.println("Not a Leap Year");
                }

            }
            else {
               // System.out.println("Not divisible by 100");
                System.out.println("Leap Year");
            }

        }
        else {
            System.out.println("Not a leap year");
        }

        sc.close();
    }
}