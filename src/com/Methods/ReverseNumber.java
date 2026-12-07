package com.Methods;
import java.util.Scanner;
public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
      int res=reverse(n);
      System.out.println(res);
	}
	static int reverse(int n) {
		int original=n;
		int rev=0;
		while(original>0) {
			int digit=original%10;
			rev=rev*10+digit;
			original=original/10;
		}
		return rev;
	}
	

}
