package constructors;

public class Constructor2 {

	int id;
	String name;
	{
		   System.out.println("Hi");
	}
	static {
		   System.out.println("Hello");
	}
	 Constructor2(){
		 System.out.println("No arg constrtor");

	 }
	 //parameterized constructor
	 Constructor2(int id,String name){
		 System.out.println("passing values while creating obj");
		 this.id=id;
		 this.name=name;

	 }
	public static void main(String[] args) {
      System.out.println("main method Strted");
      Constructor2 c=new  Constructor2();
      c.id=1;
     c.name="Sahithya";
     c. constm();
       Constructor2 c1=new  Constructor2(2,"priya");
      c1. constm();
     // System.out.println(c.id);
      //System.out.println(c.name);
      System.out.println("main method ended");
	}
	void constm() {
		 System.out.println(id);
		      System.out.println(name);
		      System.out.println("__________________________");
	}
	
	
	}


