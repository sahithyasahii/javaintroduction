package com.operators;

public class RelationalOperators {
//Relational or comparison operators:<,<=,>,>=,==
	//it will give the boolean values-true or false
	public static void main(String[] args) {
            int  a=10;
            int b=10;
            int c=30;
            String s="Sahithya";
            String s1="Sahithya";
            System.out.println(s==s1);//true-stores in SCP-String Constant Pool
            //check the contents of the  primitive data
            String s2=new String("Sahithya");
            System.out.println(s==s2);//false 
            //checks the references or address of the object data 
            System.out.println(s.equals(s2));//true
           
            System.out.println("______________");
            System.out.println(a<b);//false
            System.out.println(a>b);//false
            System.out.println(a<=b);//true
            System.out.println(a>=b);//true
            System.out.println(a==b);//true
            System.out.println(a>c);//false
            System.out.println(a>=c);//false
            System.out.println(a<c);//true
            System.out.println(a<=c);//true
            
            
            
	}

}
