package com.lamdaExpression;

public class EmployeApplication {
public static void main(String[] args) {
	EmployeInterface addemp =(Employee emp)->{
		System.out.println("Sending info to datbase");
		System.out.println(emp);
		return "Employee Added Successfully "+emp.getEmpId()  +  emp.getName()  + emp.getSalary();

		
	};
	
	Employee emp = new Employee(100, "thiru",230.9);
	String res =addemp.apply(emp);
	System.out.println(res);
}
}
