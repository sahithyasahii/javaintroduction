package constructors;

public class EmployeCounter {
	static int id=101;
	 int employeId;
	String employeName;
	double salary;
	String department;
	EmployeCounter(String employeName,double salary){
		this.employeId=id++;
	   this.employeName=employeName;
	  this.salary=salary;	
	 this.department="Not assigned";
	}
	EmployeCounter(EmployeCounter e){
		this.employeId=id++;
	   this.employeName=e.employeName;
	  this.salary=e.salary;
	  this.department=e.department;
	}

	EmployeCounter(EmployeCounter f,String department){
		this.employeId=id++;
	   this.employeName=f.employeName;
	  this.salary=f.salary;
	  this.department=department;
	}
	public static void main(String[] args) {
		EmployeCounter c=new EmployeCounter("Sahithya",400000.00);
		c.displaydetails();
		EmployeCounter c1=new EmployeCounter(c);
		c1.displaydetails();
		EmployeCounter c2=new EmployeCounter(c1,"IT");
		c2.displaydetails();
	}
	void displaydetails() {
		System.out.println("Id is:"+employeId);
		System.out.println("Name is:"+employeName);
		System.out.println("Salary is:"+salary);
		System.out.println("Department is:"+department);
	}

}
