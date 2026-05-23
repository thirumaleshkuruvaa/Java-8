package com.defaultAndstaticmethods;

public class ClassFour  implements InterfaceOne{

	@Override
	public void printNames() {
		System.out.println("this is classfour :: printnmaes");
		
	}

	@Override
	public String getNames() {
		InterfaceOne.staticMethodOne();
		System.out.println(" this is classfour :: gettingnames");
		return " this is classfour :: getnames";
	}

}
