package com.conditionalstatements;
import java.util.Scanner;
public class AccessGrant {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string :");
		String g=sc.next();
		String string="Java";
		if(string.equalsIgnoreCase(g)) {
			System.out.println("equals");

		}	
		else {
			System.out.println("Not equals ");
		}

	}
}
