package constructors;

public class ConstructorEmployee{
int id;
String name;
double sal;


ConstructorEmployee(int id,String name,double sal){
	this.id=id;
	this.name=name;
	this.sal=sal;
	
}
	public static void main(String[] args) {
		employee e=new employee();
		e.display();

	}
 void display() {
	 System.out.println("id is:"+id);
	 System.out.println("id is:"+name);
	 System.out.println("id is:"+sal);
 }
}

class employee extends ConstructorEmployee {
//int id;
////String name;
//double sal;
	//public static void main(String[] args) {
		//ConstructorEmployee e1=new ConstructorEmployee();
		//e1.display();
		employee(){
		super(1,"sai",500000.00);
		//e.display();
		}
	
 void display() {
	 System.out.println("id is:"+id);
	 System.out.println("id is:"+name);
	 System.out.println("id is:"+sal);
 }
}
