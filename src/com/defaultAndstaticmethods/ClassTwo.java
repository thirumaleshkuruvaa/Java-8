package com.defaultAndstaticmethods;

public class ClassTwo implements InterfaceOne {

	@Override
	public void printNames() {
	System.out.println(" in Classtwo : printing names");
		
	}

	@Override
	public String getNames() {
		System.out.println("in classtwo:getting names");
		return "class two";
	}

}
