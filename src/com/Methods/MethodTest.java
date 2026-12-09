package com.Methods;

public class MethodTest {
	void add(float a) {
		System.out.println("float");
	}
	void add(double d) {
		System.out.println("double");
	}
	public static void main(String[] args) {
		MethodTest m=new MethodTest();
		m.add(10);

	}

}
