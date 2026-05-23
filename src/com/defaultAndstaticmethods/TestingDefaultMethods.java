package com.defaultAndstaticmethods;
public class TestingDefaultMethods {

	public static void main(String[] args) {
		ClassOne one =new ClassOne();
		// accessing default methods
		
	//	one.defaultMethodOne();
		one.defaultMethodTwo();
	
		one.printNames();
		one.getNames();
		
		
		ClassTwo two =new ClassTwo();
		
	//	two.defaultMethodOne();
		two.defaultMethodTwo();
		two.printNames();
		two.getNames();
		
		ClassThree three =new ClassThree();
		// interfaceone methods
		three.defaultMethodOne();
		three.defaultMethodTwo();
		
		//interfacetwo methods 
		three.defaultMethodThree();
		three.defaultMethodFive();
		
		
		//Accessing Static Methods
		
	// 	ClassFour four = new ClassFour();
		
		InterfaceOne.staticMethodOne();
		InterfaceOne.staticMethodTwo();
	
		//checking the java version
		System.out.println(System.getProperty("java.version"));
		
	}
}
