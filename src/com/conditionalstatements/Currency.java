package com.conditionalstatements;

import java.util.Scanner;

public class Currency {

	public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter your currency in INR:");
      double currency=sc.nextDouble();
      System.out.println("Enter your choice:");
        int choice=sc.nextInt();
        double rate=0;
       
         switch(choice) {
         case 1 -> rate=83.50;
         case 2 -> rate=90.20;
         
         case 3-> rate=105.80;
         case 4 -> rate=0.55;
         default -> System.out.println("Invalid currency");
         
         }
         if(rate!=0) {
          double totalRate=currency/rate;
         System.out.println("Indian inr to other currency(USD/EUR/GBP/JPY) :"+totalRate);
         }
	}

}

