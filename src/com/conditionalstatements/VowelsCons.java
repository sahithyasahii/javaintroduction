package com.conditionalstatements;

import java.util.Scanner;

//import java.util.Scanner;

public class VowelsCons {

	public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter a character:");
         char c=sc.next().toLowerCase().charAt(0);
            if(c=='a'|| c=='e'|| c=='i'|| c=='o'||c=='u') {
            	System.out.println("Its a Vowel ");
            }
            else {
            	System.out.println("Its  a consonant");
            }
        		 }

}
