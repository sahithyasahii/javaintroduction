package constructors;

public class ConstructorInDetail {
	
	int id;
	String name;
	int age;
	
	
 ConstructorInDetail(){
	
	 }
 ConstructorInDetail(int id,String name){
		this.id=id;
		this.name=name;
 }
	public static void main(String[] args) {
//below object created with default constructor as their is
		//no constructor in class
		//now we have no -arg constructor so this is created by no-arg constructor
		 ConstructorInDetail c=new  ConstructorInDetail();
		 c.id=1;
		 c.name="Sahi";
		 c.studentInfo();
		 //System.out.println("id:"+c.id);
		 //System.out.println("name:"+c.name);
		 ConstructorInDetail c1=new ConstructorInDetail(2,"priya");
		 c1.studentInfo();
		 ConstructorInDetail c2=new ConstructorInDetail(3,"riya",22);
		 c2.studentInfo();
		 //when we create object we get default values
		 //if we want access data we need to use this to 
		 //invoke current class object data members
		 /*System.out.println("id:"+c1.id);//0
		 System.out.println("name:"+c1.name);//null
		 System.out.println("age:"+c1.age);

		 System.out.println("id:"+c2.id);//0
		 System.out.println("name:"+c2.name);
		 System.out.println("name:"+c2.age);
		 
*/
	}
	public ConstructorInDetail(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	void studentInfo() {
		 System.out.println("id:"+id);
		 System.out.println("name:"+name);
		 System.out.println("age:"+age);
		 System.out.println("__________");
	}

}
