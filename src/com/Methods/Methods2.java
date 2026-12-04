package com.Methods;
import java.util.*;
public class Methods2 {
  static int priceOfMbl=15000;
 static long bankBalance=50000L;
  static float GST=18.5F;
 static double disPercentage=12.5;
 
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Methods2 m=new Methods2();
		double gst=m.Gst1(priceOfMbl,GST);
		System.out.println(gst);
		double Discount=m.Discount(priceOfMbl, disPercentage);
		System.out.println(Discount);
		double discountprice=0.0;
		double TotalPrice=m.totalprice(priceOfMbl,Discount);
		System.out.println(TotalPrice);
		//double totalprice=0.0;
		//double gstAmount;
		double FinalPrice=m.finalPrice(TotalPrice,gst);
		System.out.println(FinalPrice);
		
		
  /* double gstAmount=priceOfMbl*(GST/100);
   System.out.println(gstAmount);
   double discountprice=priceOfMbl*(disPercentage/100);
   System.out.println(discountprice);
   double totalprice=priceOfMbl-discountprice;
   System.out.println(totalprice);
   double finalprice=totalprice+gstAmount;
   System.out.println(finalprice);*/
	}
	double Gst1(int priceOfMbl,double GST) {
		//double gstAmount=0.0;
	 double gstAmount=priceOfMbl*(GST/100);
	 return gstAmount;
	}
	double Discount(int priceOfMbl,double disPercentage) {
	 double discountprice=priceOfMbl*(disPercentage/100);
	 return discountprice;
	}
	double totalprice(int priceOfMbl,double discountprice) {
	   double totalprice=priceOfMbl-discountprice;
	   return  totalprice;
}
	double finalPrice(double totalprice, double gstAmount) {
	double finalprice=totalprice+gstAmount;
	return finalprice;
	}
}

/*
1. Write a Java Program to complete the below requirements:

a) Declare an integer literal representing the price of a mobile phone as "15000".

b) Declare a long literal representing a bank balance as "5000000000L".

c) Declare a float literal representing the GST percentage as "18.5F".

d) Declare a double literal representing the discount percentage as "12.5".

e) Calculate the GST amount and discount amount on the mobile phone price.

f) Calculate and display the final price after applying the discount and adding GST.

g) Display all the literal values and the final payable amount.
*/
