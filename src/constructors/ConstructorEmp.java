package constructors;

public class ConstructorEmp {
	static String CompanyName ="Google";
	String EmployeeName;
	Double Salary;
 
	ConstructorEmp(String EmployeeName,Double Salary){
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
	}
	
	ConstructorEmp(String EmployeeName){
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
	}
	ConstructorEmp(){
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
	}
	public static void main(String[] args) {

		ConstructorEmp e=new ConstructorEmp("sahithya",200000.00);
		e.empinfo();
		ConstructorEmp e1=new ConstructorEmp("Harshitha",100000.00);
		e1.empinfo();
		ConstructorEmp e2=new ConstructorEmp("Rani",100000.00);
		e2.empinfo();
		
	}
	void empinfo() {
		System.out.println("Company name:"+CompanyName);
		System.out.println("Employee name:"+EmployeeName);
		System.out.println("Salary:"+Salary);
	}

}
