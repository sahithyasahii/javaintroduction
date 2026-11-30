package com.langfundamentals;

public class TestDataTypes2 {
    byte b=100;
    short s=1000;
    int i=129;
    long l=27632L;
    float f=22.546242764827f;
    double d=37.09082936381273091078274092;
    char c='A';
    boolean bl=true;
    int a=b;//byte convert to int implicit type casting-widenning
    byte by=(byte)i;//int converted to byte
    //explicit type casting- narrowing
    //char can convert to int 
    int char1='A';
    //int can convert to char
    char ch=65;
	public static void main(String[] args) {
		 TestDataTypes2 t=new  TestDataTypes2 ();
       System.out.println(t.a);
       System.out.println(t.by);
       System.out.println(t.char1);
       System.out.println(t.ch);
	}

}
