package com.optionalclass;

import java.util.Optional;

public class OptionalClass {
public static void main(String[] args) {
	OptionalClass demo = new OptionalClass();
	
	//  value in the optional object
	Optional<String> optional =Optional.of("kuruva thirumalesh");
	
	Optional<String> result = demo.getValue();
	
	
	if( result.isPresent()) { //present :true otherwise false
		
		String value= result.get();
		
		System.out.println(value.toUpperCase());
	}else
	{
		System.out.println("No Value Present");
	}
	
	
	if(result.isEmpty()) {  //present :false otherwise true

		System.out.println("no value present");
	}
	else {
	String value= result.get();
		
		System.out.println(value.toUpperCase());
		
	}
}

//If Optional id empty.and then we called  get() method -> exception :NoSuchElementException

public Optional<String> getValue() {
	
	// from database
	//return "Kuruva Thirumalesh";
	//return Optional.of(null);
	
	//java suggesting 
	return Optional.empty();
	
}
}
