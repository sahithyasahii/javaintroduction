package com.logicalstatements;

import java.util.Scanner;

public class CountDigits {
	static int countDig(int n,int count){
		while(n>0) {
		    int digits=n%10;	
		    count=count+1;
		    n=n/10;
		}
		return count;
	}

	public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);	
     System.out.println("Enter a number");
     int n =sc.nextInt();
     int count=0;
     System.out.println(countDig(n, count));
     
	}

}
