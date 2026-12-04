package com.javaintroduction;

public class Calculate {
	static int a = 10;
	static int b = 20;


	public static void main(String[] args) {
		int sum1= methodcal(a, b);
		int difference1 = methodcal1(a, b);
		int mul1 = methodcal2(a, b);
		int division1 = methodcal3(a, b);
		int modulus1 = methodcal4(a, b);
		 System.out.println("Sum is :" +sum1);
		 System.out.println("Difference is :" + difference1);
		 System.out.println("Multiplication is :" +mul1);
		 System.out.println("Division is :" +division1);
		 System.out.println("Modulus is :" +modulus1);
	}

	static int methodcal(int a, int b) {
		int sum = a + b;
		return sum;
	}
	static int methodcal1(int a, int b) {
		int difference = a - b;
		return difference ;
	}
	static int methodcal2(int a, int b) {
		int mul= a * b;
		return mul ;
	}
	
	static int methodcal3(int a, int b) {
		int division= a / b;
		return division;
	}
	
	static int methodcal4(int a, int b) {
		int modulus= a % b;
		return modulus;
	}
}
