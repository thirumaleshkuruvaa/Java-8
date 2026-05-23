package com.methodreferences;

public class Student {
private int id;
private String name;
private String gender;
private double salary;

//static method
static boolean validateStudentDetails(Student student) {
	if(student.getId() !=0 && student.getName()!=null) 
		return true;
	return false;
	}


//non static method/instance method
 boolean validateStudentDetails1(Student student) {
	if(student.getId() !=0 && student.getName()!=null) 
		return true;
	return false;
	}
 
//no method args
 boolean validSalary() {
	 return this.getSalary()>0?true:false;
 }
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public Student(int id, String name, String gender, double salary) {
	super();
	this.id = id;
	this.name = name;
	this.gender = gender;
	this.salary = salary;
}


}
