package com.functionalinterface;

public class FunctionInterface {
    public static void main(String[] args) {

        java.util.function.Function<String, Integer> lengthOfString = 
            (String str) -> {
                return str.length();
                
            };

        Integer result = lengthOfString.apply("Kuruva Thirumalesh");
        System.out.println(result);
    }
}