package com.Methods;
import java.util.Scanner;
//iii) With Return type + No Parameters 
public class WithReturnNoParam {
Scanner sc=new Scanner(System.in);
	void main() {
		studentid();
		namee();
		System.out.println("Successfully Recorded");
	}
	int studentid() {
		int id =0;
		System.out.println("Enter student id ");
		id=sc.nextInt();
		//System.out.println(id);
		return id;
	}
	String namee() {
		System.out.println("Enter name:");
		sc.nextLine();
		String name=sc.nextLine();
		return name;
	}
	

}
