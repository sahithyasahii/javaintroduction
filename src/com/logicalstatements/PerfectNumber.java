package com.logicalstatements;

import java.util.Scanner;

public class PerfectNumber {
	static boolean factorsOfNumber(int n) {
		boolean status=false;
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
			
				sum=sum+i;
			}
		
		}
		if(sum==n) {
			status=true;
		}
	
		return status;

	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  a number :");
		int n =sc.nextInt();
	    boolean flag=factorsOfNumber(n);
		if(flag) {
			System.out.println("Perfect number");
		}
		else {
			System.out.println("Not a perfect number ");
		}
	}

}
