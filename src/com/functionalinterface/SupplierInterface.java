package com.functionalinterface;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierInterface {
	public static void main(String[] args) {
		
	
	Supplier<String> supplier = () -> {
		return "Hello World";
	};
	
	   System.out.println(supplier.get());

  
	Supplier<Integer> otpGenerator = () ->
		new Random().nextInt();
	
	System.out.println(otpGenerator.get());
	System.out.println(otpGenerator.get());
	System.out.println(otpGenerator.get());
	
	
	
	 int random =1000 +  new Random().nextInt(9000);

     System.out.println("Your 4-digit OTP is: " + random);
	}
	
}