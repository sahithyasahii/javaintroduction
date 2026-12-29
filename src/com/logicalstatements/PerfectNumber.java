package com.logicalstatements;

import java.util.Scanner;

public class PerfectNumber {
	static void factorsOfNumber(int n) {
		int original=n;
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				System.out.println(i);
				
			}
			sum=sum+i;
		}
		System.out.println(n);
		
		if(original==sum) {
			System.out.println("Perfect number");
		}
		else {
			System.out.println("Not a perfect number ");
		}
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  a number :");
		int n =sc.nextInt();
		System.out.println("Factors of a given number: ");
	    factorsOfNumber(n);

	}

}
