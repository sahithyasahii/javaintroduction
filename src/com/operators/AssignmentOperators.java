package com.operators;

public class AssignmentOperators {
//also called compound operators
	//operators like +=,-=,*=,/=,%=
	public static void main(String[] args) {
		int a=10;
		//a=a+4.5;  -error cannot convert double to int 
		//so we use compound operator
		a+=4.5;
		a-=3.5;
		a*=2;
		a/=2;
	System.out.println("Value of a : "+a);

	}

}
