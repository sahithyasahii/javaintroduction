package com.conditionalstatements;

import java.util.Scanner;

public class StringVowelConsanant {

	public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
System.out.println("Enter a string");
     	  String st=sc.next().toLowerCase();
               if(st.contains("a")|| st.contains("e")||st.contains("i")||st.contains("o")||st.contains("u")) {
            	   System.out.println("String have a vowel");
               }
               else {
            	   System.out.println("string Not have  vowel");
               }
   
              
          
	}

}
