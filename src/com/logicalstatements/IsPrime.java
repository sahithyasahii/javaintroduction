package com.logicalstatements;

import java.util.Scanner;

public class IsPrime {
	static boolean isPrime(int n) {
		boolean status =false;
		int count=0;
		for(int i=1;i<=n;i++) {
		
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) {
	          status=true;
		}
		
		  return status;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ");
		int n=sc.nextInt();
		boolean flag=isPrime(n);
		if(flag) {
		System.out.println("is prime");
		
		
	}
		else System.out.println("Not a prime");

}
}
