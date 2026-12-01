package com.langfundamentals;
import java.math.*;

public class TestDataTypes7 {
    BigInteger b1=new BigInteger("100");
    BigInteger b2=new BigInteger("200");
    BigDecimal d1=new BigDecimal("10.0");
    BigDecimal d2=new BigDecimal("20.0");
    
  
	public static void main(String[] args) {
		TestDataTypes7 t=new TestDataTypes7();
		System.out.println(t.b1);
		System.out.println(t.b2);
		System.out.println(t.b1.add(t.b2));
		System.out.println(t.b1.subtract(t.b2));
		System.out.println(t.b1.multiply(t.b2));
		System.out.println(t.b1.divide(t.b2));
		System.out.println(t.d1);
		System.out.println(t.d2);
		System.out.println(t.d1.add(t.d2));
		System.out.println(t.d1.subtract(t.d2));
		System.out.println(t.d1.multiply(t.d2));
		System.out.println(t.d1.divide(t.d2));
	}

}
