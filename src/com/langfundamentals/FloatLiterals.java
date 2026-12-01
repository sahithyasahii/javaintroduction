package com.langfundamentals;

public class FloatLiterals {

	float f=100;
	float f1=100f;
	float f2=100.0f;
	float f3=0123;//octal - .0 will be added
	float f4=0x123f;//hexadecimal-.0
	float f10=0x123f;
	float f5=0123.f;
	float f6=0b1010;
	float f7=0xaf12312;
	float f8=0xaf12312;
	//float f8=0xaf12312.f;//Invalid hex literal number
	float f9=0123f;
	public static void main(String[] args) {
		FloatLiterals f1=new FloatLiterals();
            System.out.println(f1.f);
            System.out.println(f1.f1);
            System.out.println(f1.f2);
            System.out.println(f1.f3);
            System.out.println(f1.f4);
            System.out.println(f1.f5);
            System.out.println(f1.f6);
            System.out.println(f1.f7);
            System.out.println(f1.f8);
            System.out.println(f1.f9);

            System.out.println(f1.f10);
            
            
            
            
            
            
	}

}
