package com.langfundamentals;

public class Literals {
      int a=567;
      int b=5670;//Decimal Literals 0->9
      int c=0127;//started with 0 so it is Octal literal
      int d=0120;//-8^2*1+8^1*2+8^0*0=64+16+0=80
      //int e=0897;//The literal 0897 of type int is out of range
  	///Any numbers starts with 0X or 0x will consider 
		/// as Hexa-Decimal Literals.
     /// HexaDecimal Literals base is 16 --> 0 to 9
     ///  & a-f/A-F--> a=10 b=11 c=12 d=13 e=14 f=15
      int f=0x123;//123-16^2*1+16^1*2+16^0*3=256+32+3=291
       int g =0X12345;
     ///   Any number starts with 0b or 0B will consider as 	Binary Literals.
     ///   Binary Literals base is 2 --> 0 to 1 
     ///   1010 --> *2^3*1 +2^2*0 +2^1*1 +2^0*0 = 8 + 2 = 10 
      int h=0b1010;
      int i=0B10101000100;
	public static void main(String[] args) {
		Literals l=new Literals();
          System.out.println(l.a);
          System.out.println(l.b);
          System.out.println(l.c);
          System.out.println(l.d);
          System.out.println(l.f);
          System.out.println(l.g);
          System.out.println(l.h);
          System.out.println(l.i);
          System.out.println(l);//.Literals@2b2fa4f7-Hexadecimal literal
          System.out.println("hashcode : " + l.hashCode());
	}
	

}
