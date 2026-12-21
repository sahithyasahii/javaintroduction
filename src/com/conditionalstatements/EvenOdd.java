package com.conditionalstatements;
import java.util.Scanner;
public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter a number:");
		int num=sc.nextInt();

		if(num%2==0) {
			System.out.println("even");
		System.out.println("if block");
		}
		 else        
			 System.out.println("odd");
		System.out.println("else block");
         
	}
}
