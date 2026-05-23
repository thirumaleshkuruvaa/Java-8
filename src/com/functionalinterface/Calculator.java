package com.functionalinterface;

public class Calculator implements CalOperation {

	
	@Override
	public int add(int value1, int value2) {
		
		return value1 + value2;
	}
	
	
	public static void main(String[] args) {
	Calculator cal =new Calculator();
	System.out.println(cal.add(10, 20));

	}

	

}
