package com.methodreferences;
@FunctionalInterface
public interface StudentValidation {
	
	//taking in student details and checking id,name :true
	boolean isValidStudent(Student student);

}
