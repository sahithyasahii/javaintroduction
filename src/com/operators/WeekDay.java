package com.operators;

import java.util.Scanner;

public class WeekDay {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String yn="";
		do {
			System.out.println("Enter  a day number:");
			int day=sc.nextInt();	
			switch(day) {
			case 1:
				System.out.println("Monday");
				break;
			case 2: 
				System.out.println("Tuesday");
				break;
			case 3:
				System.out.println("Wednesday");
				break;
			case 4:
				System.out.println("Thursday");
				break;
			case 5:
				System.out.println("Friday");
				break;
			case 6 :
				System.out.println("Saturday");
				break;
			case 7:
				System.out.println("sunday");
                 break;
			default:
				System.out.println("Invalid day number ");
			}
			System.out.println("do you want to continue click y/n");
			yn=sc.next();
		} while(yn.equalsIgnoreCase("y"));
		System.out.println("Exit");
		

	sc.close();
}
}


