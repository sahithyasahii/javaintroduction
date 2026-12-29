package com.logicalstatements;

import java.util.Scanner;

public class EvenOdd {
	static void evenOdd(int n) {
		System.out.print("Even numbers :");
		for(int i=2;i<=n;i=i+2) {
			//if(i%2==0) {
				System.out.print(i+" ");
			//}
		}

		System.out.print("\nOdd numbers: ");
		for(int i=1;i<=n;i=i+2) {
			//if (i%2==1) {
				System.out.print(i+" ");
			//}
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  a number :");
		int n=sc.nextInt();
             evenOdd(n);
             
	}
}

