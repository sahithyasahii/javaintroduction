package com.operators;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter units");
		int units=sc.nextInt();
		double res=0;
		if(units<0) {
			System.out.println("invalid units");
		}
		else if (units<=50) {
			System.out.println("per unit:₹0.50/unit");
		 res=units * 0.50;

		
		}
		else if(units <=150 && units >=51) {
			System.out.println("per unit:₹0.75/unit");
			res=units * 0.75;
		}
		else if(units <=250 && units >=151) {
			System.out.println("per unit:₹1.20/unit");
		 res=units * 1.20;
			
		}
		else {
			System.out.println("per unit: ₹1.50/unit");
			 res=units * 1.50;
			
		}
		System.out.println("Electricity bill"+ res);
		
		}
		
	}
	


