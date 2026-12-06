package com.Methods;

public class MethodsNoReturnParameters {
//2)NO return type+with parameters
	public static void main(String[] args) {
		MethodsNoReturnParameters m=new MethodsNoReturnParameters ();
		//call by values
		add(10,10);
		m.sub(20,10);
		mul(4,3);
		div(10,5);
		m.modu(10,3);
	}
	
	// Whenever the method is with parameters, 
	//the method must called by arguments.
         static void add(int a,int b) {
        	    System.out.println("Addition on 2 numbers:"+(a+b));
         }
         void sub(int a,int b) {
        	 System.out.println("Subtaction on 2 numbers:"+ (a-b));
         }
         static void mul(int a,int b) {
     	    System.out.println("Multiplication on 2 numbers:"+a*b);
      }
         static void div(int a,int b) {
     	    System.out.println("Division on 2 numbers:"+a/b);
      }
         void modu(int a,int b) {
        	 System.out.println("modulius on 2 numbers:"+ a%b);
         }
	}
