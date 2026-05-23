package com.defaultAndstaticmethods;

public class ClassThree implements InterfaceOne ,  InterfaceTwo {

	@Override
	public void printNames() {
	System.out.println("printing namesof classthree");
		
	}

	public String getNames() {
		
		System.out.println(" getting names of classthree");
		return null;
	}

	@Override
	public void defaultMethodFive() {
		
		InterfaceOne.super.defaultMethodFive();
		InterfaceTwo.super.defaultMethodFive();
	}

	

}
