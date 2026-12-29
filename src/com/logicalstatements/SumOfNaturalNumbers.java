package com.logicalstatements;

import java.util.Scanner;

public class SumOfNaturalNumbers {
	static  int sumOfNatural(int n,int sum) {
		for(int i=0;i<=n;i++) {
			sum=sum+i;
		}

		return sum;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//System.out.println("Enter a start number:");
		//int s=sc.nextInt();
		// System.out.println("Enter a end number :");
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		int sum=0;
		int sumOfNumbers=sumOfNatural(n,sum);
		System.out.println("Sum is :"+sumOfNumbers);
	}
		
}
