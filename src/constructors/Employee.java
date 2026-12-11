package constructors;

public class Employee {
	int id;
	String name;
	double sal;
	int age;
	
//as java compile provudes default constructor
	//why we need to create no arg constructor?
	///A:to assign the user defined values we create no-arg constructor
	/// A:when we have parameterized constructor ,java compiler will not provide default constructor
	/// so to create a object without passing values we need to create no-arg constructor
	public Employee() {
		super();
		id=101;
	name="vanisi";
	sal=10000.00;
		age=22;
	}
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Employee(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public Employee(int id, String name, double sal, int age) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.age = age;
	}
	public static void main(String[] args) {
		Employee e=new Employee();
		e.empInfo();
		Employee e1=new Employee(102,"gopi");
		e1.empInfo();
		Employee e2=new Employee(103,"hari",200.00);
		e2.empInfo();
		Employee e3=new Employee(104,"radha",300.00,23);
		e3.empInfo();
		
	}
	void empInfo() {
		System.out.println("id is :"+id);
		System.out.println("name is :"+name);
		System.out.println("sal is :"+sal);
		System.out.println("age is :"+age);
		System.out.println("_________");
	}

}
