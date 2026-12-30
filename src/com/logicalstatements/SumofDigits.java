package com.logicalstatements;

import java.util.Scanner;

public class SumofDigits {
	static int sumOfDigits(int n,int sum) {
		
		while(n>0) {
		   int m=n%10;
		   sum=sum+m;
		   n=n/10;
		}   
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int n=sc.nextInt();
		int sum=0;
		 System.out.println("sum of digits:"+sumOfDigits(n,sum));
	}

}
