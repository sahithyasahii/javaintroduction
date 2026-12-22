package com.conditionalstatements;

import java.util.Scanner;

public class StudentGrading {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks:");
		int marks=sc.nextInt();
		if(marks>100 || marks<0) {
			System.out.println("Invalid marks");
		}
		else if (marks >=90) {
			System.out.println("Grade A");
		}
		else if(marks>=80) {
			System.out.println("Grade B");
		}
		else if(marks>=70) {
			System.out.println("Grade C");
		}
		else if(marks>=60) {
			System.out.println("Grade D");
		}
		
		else {
			System.out.println("Failed!!");
		}
		sc.close();
		}
	}

