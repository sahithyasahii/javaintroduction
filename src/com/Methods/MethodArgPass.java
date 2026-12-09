package com.Methods;
import java.util.*;
public class MethodArgPass {

	public static void main(String[] args) {
		//MethodArgPass p=new MethodArgPass();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a:");
		int a=sc.nextInt();
		System.out.println("Enter b:");
		int b=sc.nextInt();
		int res=add(a,b);
		System.out.println("Addition :"+res);
		System.out.println("Enter c:");
		int c=sc.nextInt();
		int res2=sub(res,c);
		System.out.println("Subtraction :"+res2);
		System.out.println("Enter d:");
		int d=sc.nextInt();
		int res3=mul(res2,d);
		System.out.println("Multiplication :"+res3);
		System.out.println("Enter e:");
		int e=sc.nextInt();
		int res4=div(res3,d);
		System.out.println("Division :"+res4);
	}
	static int add(int a,int b) {
		int sum=a+b;
		return sum;
	}
	static int sub(int sum,int c) {
		int diff=sum-c;
		return diff;
	}

	static int mul(int diff,int d) {
		int mul=diff *d;
		return mul;
	}

	static int div(int mul,int e) {
		int div=mul / e;
		return div;
	}
	

}
