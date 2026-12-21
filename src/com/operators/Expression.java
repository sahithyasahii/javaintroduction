package com.operators;

public class Expression {

	public static void main(String[] args) {
		//int a = 10, b = 5, c = 3;
		int a=15,b=18,c=19;
int d=(a*a ++)+(--a)+(b--)-(--b*b)+(c*c++);
	//	int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;
		System.out.println("value of d :"+d);
	}

}
