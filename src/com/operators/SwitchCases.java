package com.operators;

import java.util.Scanner;

public class SwitchCases {

	public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter statuscode ");
        int statusCodes=sc.nextInt();
       switch(statusCodes) {
       case 200: System.out.println("success");
       break;
       case 201:System.out.println("created");
       break;
       case 204:System.out.println("no content");
       break;
       case 400	:System.out.println("Bad request");
       break;
       case 401	:System.out.println("Authentication required");
       default:
    	   System.out.println("invalid status code");
        }
	}

}
