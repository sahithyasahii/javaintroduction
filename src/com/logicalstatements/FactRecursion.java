package com.logicalstatements;

import java.util.Scanner;

public class FactRecursion {
	static int fact(int n) {
		  int fact=1;
		  //n=5
		  if(n==1||n==0) {
			  return 1;
		  }
		  // 120
		  //5*fact(4)-24
		  //4*fact(3)-6
		  //3*fact(2)-2
		  //2*fact(1)-1
		  //1
		  return n*fact(n-1);
	}

	public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter a number ");
         int n =sc.nextInt();
         int factNum=fact(n);
         System.out.println("factorial of a given number :"+factNum);
         
	}

}
