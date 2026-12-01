package com.langfundamentals;

class Cat{
	 String name;
}
public class TestDataTypes6 {
	// Pre-Defined Normal Object Data Types[classes]
	String s1="Sahithya";//string literals :store in CSP
	String s2="Sahithya";//Constant string pool
	String s3 = new String("Sahithya");//string objects
    String s4 = new String("Sahithya");//store in HEAP
    String a = "Java";
    String b = new String("Java");
    String c=b.intern();
 // intern() is a method of the String class that returns
    //the canonical representation of a String from the String Constant Pool.

    //In simple words: It helps us get the pooled String object instead of keeping a separate String object reference.
    StringBuffer sb = new StringBuffer("Hello Java");

    
   Cat c1=new Cat();
	public static void main(String[] args) {
		TestDataTypes6 t=new TestDataTypes6();
		System.out.println(t.s1);
		System.out.println(t.s2);
		System.out.println(t.s1==t.s2);//compares references
		System.out.println(t.s3==t.s4);//address of objects
		System.out.println(t.s1.equals(t.s2));//compares contents
		System.out.println(t.s3.equals(t.s4));
		System.out.println(t.a == t.b);//false
	    System.out.println(t.a.equals(t.b));
	    System.out.println(t.sb);
	    System.out.println(t.c);
	    System.out.println(t.c==t.a);//with intern true
	    String s = "Hello";//immutable so concat
	    s=s.concat(" Java");//and store in same variable
	    System.out.println(s);
	    StringBuilder sb1=new StringBuilder("Hii");//mutable
	    sb1=sb1.append(" java");
	    System.out.println(sb1);
	    StringBuilder sb2=new StringBuilder("today");
	    StringBuilder sb3=new StringBuilder(" is Tuesday");
	    StringBuilder sb4=new StringBuilder(" is Tuesday");
	    System.out.println(sb2==sb3);
	    
	    System.out.println(sb2.equals(sb3));
	    System.out.println(sb2.toString().equals(sb3.toString()));
	    System.out.println(sb3.toString().equals(sb4.toString()));
	    sb2.append(" is a good day");
	    System.out.println(sb2);
	    System.out.println(sb2.length());//19
	    System.out.println(sb2.capacity());
	    System.out.println(sb3.capacity());
	    //Default capacity = 16 + initial string length (5) = 21.
	     StringBuffer sb5 = new StringBuffer("Java");

	        sb5.append(" Programming");

	        System.out.println(sb5);
	        System.out.println(sb5.length());
	        System.out.println(sb5.capacity());
	        StringBuffer sb6 = new StringBuffer("Hello");
	        StringBuffer sb7 = new StringBuffer("Hello");

	        System.out.println(sb6 == sb7);
	        System.out.println(sb6.equals(sb7));
	        
	        Cat c1=new Cat();
	        c1.name="Cat";
	        System.out.println(c1.name);//null
	        
	        t.c1.name="Cat is cute";
	        System.out.println(t.c1.name);//null
	}

}
