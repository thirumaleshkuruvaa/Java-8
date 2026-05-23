package com.methodreferences;


public class MethodReference {
	public static void main(String[] args) {
		
		//Lamda Expression of abstractmethod
		convertToUpperCase toUpperCase =(value) ->	{
			return value.toUpperCase();
		};
		
		
		System.out.println(toUpperCase.convertToUpperCase("Java method reference"));
		
		
		
		// by using vmethod reference
		
		//re using/excueting a pre defiend method  fromstring class
		//assigining that meyhod reference of class
		convertToUpperCase upperCaseTwo =String::toUpperCase;
		System.out.println(upperCaseTwo.convertToUpperCase("Java Mehtod reference"));
		
		
		Student st = new Student(1, "thiru", "male", 32891.0);
		
		//Static Methods 
		StudentValidation  validStudent =Student::validateStudentDetails;

		//validating  Student Details
	
		System.out.println(validStudent.isValidStudent(st));
		
		//non static /instance method
		//create instance  for the class where the method is located
	
		StudentValidation validStudentEmploye = st::validateStudentDetails1;
		System.out.println(validStudentEmploye.isValidStudent(st));
		
		//access instance methods with class name also
		
		StudentValidation salaruValidation = Student :: validSalary;
		System.out.println(salaruValidation.isValidStudent(st));
		
		
}
	
}
