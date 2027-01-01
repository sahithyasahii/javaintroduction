package com.logicalstatements;

import java.util.Scanner;

//0 1 1 2 3 5 8 13 21 35 
//n1=0,n2=1 n3=n1+n2
//n3=n2
public class FibonacciSeries {
	 static  void fibonaci(int n){
	   int n1=0;
	   int n2=1;
System.out.print(n1+" "+n2);
	   for(int i=1;i<=n-2;i++) {
		   int n3=n1+n2;
		   System.out.print(" " +n3);
		   n1=n2; 
		   n2=n3;
	
	   }
	    }

	public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
           System.out.println("Enter the range");
           int n=sc.nextInt();
           fibonaci(n);
         
	}

}
