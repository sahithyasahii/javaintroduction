package constructors;
import java.util.Scanner;
public class Constructor1 {
	//constructor same like class name
	//it has no return tyoe and no params
	//it executes automatically when an object is created 
	Scanner sc=new Scanner(System.in);
	 Constructor1 (){
		 System.out.println("Enter your id:");
		 int id=sc.nextInt();
		 System.out.println("Enter your name:");
		 sc.nextLine();
		 String name=sc.nextLine();
		 System.out.println("Enter your Branch:");
		 String branch=sc.nextLine();
		 System.out.println("id:"+id);
		 System.out.println("Name:"+name);
		 System.out.println("Branch:"+branch);
		 
	 }
	public static void main(String[] args) {
		System.out.println("Main method started");
		Constructor1 c=new Constructor1();
		System.out.println("Main method ended");
		
	}

}
