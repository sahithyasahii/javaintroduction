package com.Methods;

public class MethodPractice {
    //1)No return type +No parameters
    static void hello() {
    	System.out.println("Heloooo methods!!!!");
    }
    void String(){
    	System.out.println("vcube Technologies");
        }
    static void hii() {
    	System.out.println("Hiii static method ");
    }
    static void print() {
    	System.out.println("just printing");
    	return;
    }
    
	public static void main(String[] args) {
		System.out.println("Main method started");
		MethodPractice m=new MethodPractice();
		print();//static
		MethodPractice.hello();//static method with class name
		m.String();//instance with ORV
		//hello();
		hii();
		//print();
		System.out.println("Main method ended");
	}

}
