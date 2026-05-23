package com.optionalclass;

import java.util.Optional;

public class OptionalClassPractice {

	public static void main(String[] args) {
		
		// creating Optional without null /null not be allowed
		Optional<String> name =Optional.of("Kuruva Thirumalesh");
		
		if(name.isPresent()) {
		System.out.println(name.get());
		}
		
	name.ifPresent(n->System.out.println(n));
	
        // creating Optional with null/null will be allowed
		Optional<String> name1 = Optional.ofNullable(null);
		name1.ifPresent(System.out::println);
		System.out.println(name1.orElse("Default Name"));
		System.out.println(name1.orElseThrow( () -> new RuntimeException(" No name found ")));
		/* System.out.println(name1); */// Output: Optional.empty
		
		
		
		
		
	}

}
