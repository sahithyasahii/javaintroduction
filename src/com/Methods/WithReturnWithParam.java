package com.Methods;
import java.util.*;

//iii) With Return type + with Parameters 
public class WithReturnWithParam {
	Scanner sc=new Scanner(System.in);
        void main() {
        	System.out.println("Enter side:");
        	int s1=sc.nextInt();
	    float s=square(s1);
		System.out.println("Area of square is :"+s);
	 	System.out.println("Enter length :");
	 	int len=sc.nextInt();
	 	System.out.println("Enter breadth :");
	 	int bdh=sc.nextInt();
	 	double r=Rectangle(len,bdh);
		System.out.println("Area of Rectangle is :"+r);
		System.out.println("Enter Base : ");
		double base = sc.nextDouble();
		System.out.println("Enter Height : ");
		double height = sc.nextDouble();
		double arTri =Triangle(base, height);
		System.out.println("Area Of Triangle is  : " + arTri);

		System.out.println("Enter Radius : ");
		double radius = sc.nextDouble();
		double arCir = circle(radius);
		System.out.println("Area Of circle : " + arCir);
        }
	float square(float side) {
		side=side*side;
		return side;
	}
	double Rectangle(double length, double breadth) {
		return length * breadth;
	}


	double circle(double radius) {
		return Math.PI * radius * radius;
	}

	double Triangle(double base, double height) {
		double arTri = 0.0;
		arTri = 0.5 * base * height;
		return arTri;
	
}
}
