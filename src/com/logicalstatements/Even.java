package com.logicalstatements;

import java.util.Scanner;

public class Even {
	static int evenNum(int n){
		int sum=0;
		for (int i=1;i<=n;i++) {
			if(i%2==0) {
				sum=sum+i;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  a number:");
		int n=sc.nextInt();
		System.out.println("sum of even numbers in a given range :"+evenNum(n));
		
	}
}
