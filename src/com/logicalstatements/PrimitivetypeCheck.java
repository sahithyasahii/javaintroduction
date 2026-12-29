package com.logicalstatements;

import java.math.BigInteger;
import java.util.Scanner;

public class PrimitivetypeCheck {

	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
      for(BigInteger i=BigInteger.ONE;i.compareTo(BigInteger.valueOf(5))<=0;i=i.add(BigInteger.ONE)) {
    	 
      System.out.println(i);
      }
	}

}
