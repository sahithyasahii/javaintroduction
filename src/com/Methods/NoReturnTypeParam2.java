package com.Methods;
import java.util.Scanner;
public class NoReturnTypeParam2 {
//No return type +with parameters
	public  void main(String[] args) {
System.out.println("main method started");
Scanner sc=new Scanner(System.in);
System.out.println("enter your Age :");
int a=sc.nextInt();
System.out.println("your Age :"+a);
System.out.println("Enter first name :");
sc.nextLine();
String firstname=sc.nextLine();
System.out.println("Enter last name :");
String lastname=sc.nextLine();
Fullname(firstname,lastname);
System.out.println("Enter your Gender:");
char c=sc.next().charAt(0);
System.out.println("Gender is:"+c);
System.out.println("Enter your height:");
float height=sc.nextFloat();
System.out.println("Enter your Weight:");
double weight=sc.nextDouble();
heightweightinfo(height,weight);
System.out.println("Enter your family type:");
sc.nextLine();
String fam=sc.nextLine();
System.out.println("How many in total :");
int num=sc.nextInt();
familytypeinfo(fam,num);
System.out.println("Main method ended");
	}
	 void age(int a) {
		System.out.println(a);
	}
	 
	 void Fullname(String firstname,String lastname)
	 {
		 String fullname=firstname+" " +lastname;
		 System.out.println("Full name is:"+fullname);
	 }
	 void gender(char c) {
		 System.out.println("Enter your Gender:"+c);
	 }
	 void heightweightinfo(float height,double weight) {
		 System.out.println("height is:"+height);
		 System.out.println("weight is"+weight);
	 }
	 void familytypeinfo(String fam,int num) {
		System.out.println(fam+" "+num);
	 }
	 
	 }
	 

