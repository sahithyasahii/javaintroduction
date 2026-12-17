package com.operators;
import java.util.Scanner;
public class SwappingBitwise {
//Bitwise Operators-&,|,~,^
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a  :");
		int a=sc.nextInt();
		System.out.println("Enter b :");
		int b=sc.nextInt();
		
		a=a^b;
		System.out.println("a " + a);
		b=a^b;
		System.out.println("b " + b);

		a=a^b;
		System.out.println("a " + a);

		System.out.println("value of a:"+a);
		System.out.println("Value of b :"+b);
		
         
	}

}
