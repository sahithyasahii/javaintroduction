package com.conditionalstatements;

import java.util.Scanner;

public class PocIfElse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name:");
		String name=sc.nextLine();
		System.out.println("Hii "+""+name);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("Eligible to register");
			System.out.println("Enter your qualification:");
			int qualification=sc.nextInt();
			if(qualification==1) {
				System.out.println("B.Tech");
				System.out.println("Eligible for Software Developer");
			}
			else if (qualification==2) {
				System.out.println("BCA"); 
				System.out.println("Eligible for Junior Developer");
			}
			else if (qualification==3) {
				System.out.println("MCA"); 
				System.out.println("Eligible for Senior Developer.");
			}
			else {
				System.out.println("No matching qualification");
			}
			System.out.println("Enter your experience");
			String experience=sc.next();
			if(experience.equalsIgnoreCase("0")) {
				System.out.println("Fresher jobs");

			}
			else if(experience.equalsIgnoreCase("1-2")) {
				System.out.println("Junior Developer jobs");

			}
			else if(experience.equalsIgnoreCase("3-5")) {
				System.out.println("Software Developer jobs");

			}
			else if(experience.equalsIgnoreCase("6")||experience.equalsIgnoreCase("6+")) {
				System.out.println("Senior Developer jobs");

			}
			else {
				System.out.println("Invalid Experience");

			}
			System.out.println("Interview shortlisting criteria");
			System.out.println("Enter score");
			int skillScore=sc.nextInt();
			if(skillScore>100 || skillScore<0) {
				System.out.println("Invalid score");
			}
			else if(skillScore>=80) {
				System.out.println("Shorlisted");
			}
			else if(skillScore >=60) {
				System.out.println("Technical assessment required");
			}
			else {
				System.out.println("Not shortlisted");
			}
			System.out.println("Your application status: ");
			boolean finalApplicationStatus=age>=18 && (qualification==1||qualification==2||
					qualification==3)&& (experience.equals("0") ||
					experience.equals("1-2") ||
					experience.equals("3-5")||experience.equals("6")||experience.equals("6+")) &&
					(skillScore>=60 && skillScore <=100);
			if(finalApplicationStatus) {
				System.out.print("Application Accepted"); 
			}else {
				System.out.print("Application Rejected");
			}


		}
		else {
			System.out.println("Not eligible");
		}
	}

}
