package com.operators;
import java.util.Scanner;
public class StudentTotalAvgMarks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks in subject 1:");
         int a=sc.nextInt();
     	System.out.println("Enter marks in subject 2:");
        int b=sc.nextInt();
    	System.out.println("Enter marks in subject 3:");
        int c=sc.nextInt();
        int total=a+b+c;
        System.out.println("Total marks of the student: "+total);
        int avg=total/3;
        System.out.println("Average marks of the student: "+avg);
	}

}
