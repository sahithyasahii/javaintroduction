package com.langfundamentals;

public class TestDataTypes3 {


	public static void main(String[] args) {
		byte a=10;
		//a=a+10;
		//In Java, when you perform arithmetic operations on 
		//byte, short, or char,
		//Java automatically promotes them to int
		//This is called "Numeric Promotion"  ..
		//Java automatically performs the
		//solution:either type cast or use compound assignment +=
		//required type casting for compound assignment (+=).
		byte a1=(byte) (a+10);//20
		byte a2=20;
		a1+=20;//40
		a2 += 20;//40
		System.out.println(a1);
		System.out.println(a2);
}
}
