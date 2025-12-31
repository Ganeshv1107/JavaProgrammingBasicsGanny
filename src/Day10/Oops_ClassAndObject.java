package Day10;

import java.util.Scanner;

public class Oops_ClassAndObject {
	
	
	/*int eid;
	String ename;
	String job;
	int salary;
	*/
	
	public void display() {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the employee id ");
		int empid = sc.nextInt();
		
		System.out.println("Enter the employee name");
		String empname = sc.next();
		System.out.println("Enter the job ");
		String empjob = sc.next();
		System.out.println("Enter the employee salary");
		int empsal = sc.nextInt();
		
		System.out.println("Employee id is: " +empid);
		System.out.println("Employee name is :" +empname);
		System.out.println("Employee job name is: "+empjob);
		System.out.println("Employee salary is: "+empsal);

	}

	public static void main(String[] args) {
		
		Oops_ClassAndObject emp = new Oops_ClassAndObject();
		/*emp.eid=101;
		emp.ename="john";
		emp.job="TCS";
		emp.salary=40000;
		*/
		
		emp.display();
		

	}

}
