package com.conditionalstatements;

import java.util.Scanner;

public class VoteEligibilty {

	public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
           System.out.println("Enter age:");
           int age=sc.nextInt();
           if(age>=60 ||age>=18 ) {
        	   System.out.println("Senior citizen benefits");
           }
           else {
        	   System.out.println("Not eligible for voting");
        	   }
           }

}
