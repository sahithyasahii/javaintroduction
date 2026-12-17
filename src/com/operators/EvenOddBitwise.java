package com.operators;
import java.util.Scanner;
public class EvenOddBitwise {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a:");
        int a=sc.nextInt();
       // boolean res=false;
        
        if((a&1)==0) {
        	System.out.println("even");
        }
        else {
        	System.out.println("odd");
        }
	}

}
