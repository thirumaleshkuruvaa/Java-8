package com.defaultAndstaticmethods;

public interface InterfaceOne {
	
	 void printNames();
	 String getNames();
	 
	 // how to create default  methods
	default void  defaultMethodOne() {
		//logic
		System.out.println("Inside interfaceone DefaultMethodOne");
		
		
	}
	
default void  defaultMethodTwo() {
		
	//logic
		System.out.println("Inside interfaceone DefaultMethodTwo");
		
		
	}

default void  defaultMethodFive() {
	
	//logic
		System.out.println("Inside interfaceone DefaultMethodFive");
		
}

//static methods
static String  staticMethodOne() {
	System.out.println("this is staticMethodOne");
	return "this is staticmethood ";
}
static void staticMethodTwo() {
	System.out.println("This is staticMethodTwo");
}



}
