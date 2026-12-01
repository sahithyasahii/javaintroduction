package com.langfundamentals;

public class TestDataTypes5 {

	//Wrapper object data types
	Integer i1=100;
	Integer i2=100;
	Integer i3=200;
	Integer i4=200;
	Character c='C';
	Character d='C';
	Character c3 = 'H';
	Character c4 = 'H';
	Integer a=127;
	Integer b=127;
	Integer a1=128;
	Integer b1=128;	//Boolean b=true;
	
	Boolean boo1 = true;
	Boolean boo2 = true;

	Boolean boo3 = false;
	Boolean boo4 = false;

	public static void main(String[] args) {
		TestDataTypes5 t=new TestDataTypes5();
		System.out.println(t.i1);
		System.out.println(t.i2);
		System.out.println(t.i3);
		System.out.println(t.i4);
		System.out.println(t.c);
		//System.out.println(t.b);
		//java maintains Integer Cache for values -128 to 127 by default
		//so both i1,i2 refers same object 100
		//so they are equal prints "TRUE"
		System.out.println(t.i1==t.i2);
		//i3,i4 values are out of range 
		//so it creates different objects in different memory 
		//so those references points to different objects hence it prints "FALSE"
		System.out.println(t.i3==t.i4);
		System.out.println(t.i1.equals(t.i2));//compares values -true
		System.out.println(t.i3.equals(t.i4));//same
		System.out.println(t.a==t.b);
		System.out.println(t.a1==t.b1);
		System.out.println(t.c==t.d);
		System.out.println(t.c3==t.c4);
		System.out.println(t.c3.equals(t.c4));
		System.out.println(t.boo1==t.boo2);
		System.out.println(t.boo3 == t.boo4);
		System.out.println(t.boo1.equals(t.boo2));
	}

}
