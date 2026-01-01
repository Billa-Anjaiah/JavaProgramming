package OOPS;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee emp1 = new Employee();
		emp1.empid=101;
		emp1.empname="John";
		emp1.empJob="Manager";
		emp1.empSal=50000;
		emp1.display();
		
		Employee emp2 = new Employee();
		emp2.empid=102;
		emp2.empname="devid";
		emp2.empJob="Engineer";
		emp2.empSal=30000;
		emp2.display();
	}

}
