package com.operators;

import java.util.Scanner;

public class DrivingInstructions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a color");
		String color =sc.next();
		switch(color) {
		case "red" -> System.out.println("Danger");
		case "yellow" -> System.out.println("wait");
		case "green" -> System.out.println("safe");
		default -> System.out.println("invalid color ");
		}
	}

}
