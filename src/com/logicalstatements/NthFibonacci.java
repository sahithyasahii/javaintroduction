package com.logicalstatements;

import java.util.Scanner;
//Print Fibonacci numbers up to a given limit.
public class NthFibonacci {
	// 0 1 1 2 3  5 8 13 21 34 55


	static	void nthfibonaci(int n){
		int n1=0;
		int n2=1;


		int n3=0;
		n3=n1+n2;
		if(n==0) {
			System.out.println(n1);
		}
		else if (n==1) {
			System.out.println(n2); 
		}
		else {  
			for(int i=2;i<=n;i++) {
                n3=n1+n2;
			n1=n2;
			n2=n3;

		}  
			System.out.println(n3);
	}

}

public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter  a position: ");
	int n=sc.nextInt();
	nthfibonaci(n);
}

}
