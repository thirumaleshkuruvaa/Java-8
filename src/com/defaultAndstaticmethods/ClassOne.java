package com.defaultAndstaticmethods;

public class ClassOne implements InterfaceOne {

	@Override
	public void printNames() {
		System.out.println("Printing names");
		
	}

	@Override
	public String getNames() {
		
		// accessing default methods from class own method
		
		defaultMethodOne();
		
		// accessing static methods from class own method
		
		InterfaceOne.staticMethodOne();
		
		System.out.println("Getting Names");
		return "default method";
	}
	
	
	// we can override the default method in class level
	
	
	//note : we cannot override static method in class level
	
	public void  defaultMethodOne() {
		//logic
		System.out.println("inside classone  DefaultMethodOne..");
		
		
	}
	

}
