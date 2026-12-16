package com.langfundamentals;

public class Swapping {

	public static void main(String[] args) {
       int a=10;
       int b=20;
       int temp=0;
     /*  temp=a;
       a=b;
       b=temp;
       */
       a=a+b;//30->a
       b=a-b;//b=10
       a=a-b;//a=30-10=20
       System.out.println("Value of a :"+a);
       System.out.println("Value of b :"+b);
	}
}
