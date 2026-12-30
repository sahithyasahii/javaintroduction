package com.logicalstatements;

import java.util.Scanner;

public class MultTable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		
           mulTable(n);
		}
	
	
	static void mulTable(int n) {
		for(int j=1;j<=n;j++) {
		for(int i=1;i<=10;i++) {	
		
			System.out.println(j+" "+"*"+i +"="+j*i );
		}
		
		}
	}
	}

