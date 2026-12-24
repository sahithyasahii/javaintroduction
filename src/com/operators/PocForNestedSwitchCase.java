package com.operators;

import java.util.Scanner;

public class PocForNestedSwitchCase {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String yn="";
		double totalBill=0;
		do {
		System.out.println("Enter category");
		String category=sc.next();
		switch(category) {
		case "veg":{
			String vyn="";
			double totalVegBill=0;
			do {
				System.out.println("Enter veg items");
				String item=sc.next();
				switch(item) {
				case "vegbi" ->{
					double vegBiPrice=400;
					System.out.println("Veg Biryani price:"+vegBiPrice);
					totalVegBill=totalVegBill+vegBiPrice;
				}
				case "pannerb"->{
					double panBiPrice=500;
					System.out.println("Panner biryani price:"+panBiPrice);
					totalVegBill=totalVegBill+panBiPrice;
				}
				case "Gobima"->{
					double gobManPrice=400;
					System.out.println("Gobi Manchurian price:"+ gobManPrice);
					totalVegBill=totalVegBill+gobManPrice;
				}
				case "salad" -> {
					double saladPrice=400;
					System.out.println("salad price :"+saladPrice);
					totalVegBill=totalVegBill+saladPrice;
					break;
				}
				default-> System.out.println("Item not available");
				}
				System.out.println("Do you want to continue click y for yes n for no :");
				vyn=sc.next();

			}while(vyn.equalsIgnoreCase("y"));

			System.out.println("Total veg bill:"+totalVegBill);
			totalBill=totalBill+totalVegBill;
			System.out.println("Total bill: "+ totalBill);
			break;
		}
		
		
		case "non-veg":{
			double totalNonVegBill=0;
           String nvyn="";
          
         do {
        	 System.out.println("Enter an item ");
             String item=sc.next();
            switch(item) {
            case "chickenb" -> {
                double chickenBiPrice = 250;
                System.out.println("Chicken Biryani price:" + chickenBiPrice);
                totalNonVegBill = totalNonVegBill + chickenBiPrice;
            }

            case "muttonb" -> {
                double muttonBiPrice = 350;
                System.out.println("Mutton Biryani price:" + muttonBiPrice);
                totalNonVegBill = totalNonVegBill + muttonBiPrice;
            }

            case "chickenc" -> {
                double chickenCurryPrice = 300;
                System.out.println("Chicken Curry price:" + chickenCurryPrice);
                totalNonVegBill = totalNonVegBill + chickenCurryPrice;
            }

            case "fishf" -> {
                double fishFryPrice = 200;
                System.out.println("Fish Fry price:" + fishFryPrice);
                totalNonVegBill = totalNonVegBill + fishFryPrice;
            }

            case "eggb" -> {
                double eggBiryaniPrice = 180;
                System.out.println("Egg Biryani price:" + eggBiryaniPrice);
                totalNonVegBill = totalNonVegBill + eggBiryaniPrice;
                break;
            }
            default-> System.out.println("Item not available");
        }
               System.out.println("Do you want to continue click y for yes n of no");
               nvyn=sc.next();
         }while(nvyn.equalsIgnoreCase("y"));
		  System.out.println("Total veg bill:"+totalNonVegBill);
		  totalBill=totalBill+totalNonVegBill;
		 break;
		}
		default :System.out.println("Invalid Category");
		}
        System.out.println("Do you want to continue selecting categories? y/n");
		 yn=sc.next();
		
		}while(yn.equalsIgnoreCase("y"));
		System.out.println("Your Totale Bill is : " + totalBill);
		}
	}






