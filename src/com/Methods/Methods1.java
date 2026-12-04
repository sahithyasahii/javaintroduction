package com.Methods;
import java.util.*;
public class Methods1 {
 static int priceOfMbl=15000;
 static long bankBalance=50000L;
 static float GST=18.5F;
 static double disPercentage=12.5;
 
	public static void main(String[] args) {
   double gstAmount=priceOfMbl*(GST/100);
   System.out.println(gstAmount);
   double discountprice=priceOfMbl*(disPercentage/100);
   System.out.println(discountprice);
   double totalprice=priceOfMbl-discountprice;
   System.out.println(totalprice);
   double finalprice=totalprice+gstAmount;
   System.out.println(finalprice);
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
