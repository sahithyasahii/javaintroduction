package com.conditionalstatements;

import java.util.Scanner;

public class WithoutContainsVowels {

	public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
      System.out.println("Enter a string:");
            String str=sc.next().toLowerCase();
            boolean isVowel=false;
            for(int i=0;i<str.length();i++) {
            	char c=str.charAt(i);
           if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
        	         isVowel=true;
            }
	}
            if(isVowel==true) {
         	   System.out.println("string have a vowel");
            }
            else {
         	   System.out.println("string not have a  vowel");
            }
             
	}
}

