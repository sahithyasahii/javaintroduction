package com.Methods;
import java.util.*;

//iii) With Return type + No Parameters 
public class WithReturnNoparam2 {
	Scanner sc=new Scanner(System.in);
        void main() {
		double serum=serum();
		double moist=moistourizer();
		double sun=sunscreen();
		double oil=bodyoil();
		double mist=mist();
		double balm=lipbalm();
		double spray=spray();
		double totalskincare=serum+moist+sun+oil+mist+balm+spray;
		System.out.println(" Total skincare  budget is : " +totalskincare );
	}
	double serum() {
		double serum=0.0;
		System.out.println("Enter price of serum:");
		serum=sc.nextDouble();
		return serum;
	}
	double moistourizer() {
		System.out.println("Enter price of moistourizer:");

		return sc.nextDouble();
	}

	double sunscreen() {
	double sunscreen=0.0;
	System.out.println("Enter price of sunscreen:");
	sunscreen=sc.nextDouble();
	return sunscreen;
	}
	double bodyoil() {
		System.out.println("Enter price of bodyoil:");
		return sc.nextDouble();
	}
	double mist() {
		System.out.println("Enter price of mist:");
		return sc.nextDouble();
	}
	
	double lipbalm() {
		System.out.println("Enter price of lipbalm:");
		return sc.nextDouble();
	}
	double spray() {
		System.out.println("Enter price of spray:");
		return sc.nextDouble();
	}
}
