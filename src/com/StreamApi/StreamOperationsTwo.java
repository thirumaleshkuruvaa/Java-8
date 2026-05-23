package com.StreamApi;

import java.util.*;
import java.util.stream.Collectors;

public class StreamOperationsTwo {

	public static void main(String[] args) {

		ArrayList<Employe> employees =StreamApiDemo.getAllEmployees();
		
		
		// parallel stream
		// creating  parallel stream by existing stream
		employees.stream().parallel().forEach(e->System.out.println(e.getName()));
		
		//creating parallel stream by directly
		
		employees.parallelStream().forEach(e->System.out.println(e.getName()));
		
		// collect more practice
		
	//  Group by gender → names
		Map<String, List<String>> a = employees.stream()
		        .collect(Collectors.groupingBy(
		                e -> e.getGender(),
		                Collectors.mapping(e -> e.getName().toUpperCase(), Collectors.toList())
		        ));

		System.out.println(a);
		
		Map<String, List<Employe>> a1 = employees.stream()
			    .collect(Collectors.groupingBy(e -> e.getGender()));
		System.out.println(a1);
		
		
		Map<String, List<Employe>>groupCity=	employees.stream().collect(Collectors.groupingBy(e->e.getCity(),Collectors.toList()));
		
		System.out.println(groupCity);
		Map<String,List<String>> names= employees.stream().collect(Collectors.groupingBy(e->e.getCity(),Collectors.mapping(e->e.getName(),Collectors.toList())));
		System.out.println(names);
		Map<String, Double>r =employees.stream().collect(Collectors.groupingBy(e->e.getCity(),Collectors.averagingDouble(e->e.getSalary())));
	System.out.println(r);
	
	Map<Boolean, List<Employe>> result =
		    employees.stream()
		             .collect(Collectors.partitioningBy(e -> e.getSalary() > 50000));
	System.out.println(result);
	
	Map<Boolean, Long> result1 =
		    employees.stream()
		             .collect(Collectors.partitioningBy(
		                 e -> e.getSalary() > 50000,
		                 Collectors.counting()
		             ));
	System.out.println(result1);
	
	//Group by city and join names
	
	Map<String,String>groupByCityJoinNames=  employees.stream().collect(Collectors.groupingBy(e->e.getCity(),Collectors.mapping(e->e.getName(), Collectors.joining("->"))));
	System.out.println(groupByCityJoinNames);
	
	Map<String,Long> g=employees.stream().collect(Collectors.groupingBy(e->e.getCity(),Collectors.counting()));
	System.out.println(g);
	
	String res = employees.stream()
	        .map(e -> e.getName())
	        .collect(Collectors.joining(", ", "[", "]"));
	System.out.println(res);
	
	//comparator
	List<Employe> list = employees.stream()
		    .sorted(Comparator.comparing(Employe::getCity)
		            .thenComparing(Employe::getSalary)
		            .reversed())
		    .collect(Collectors.toList());
	/* .toList(); */
	System.out.println(list);

	

		// primitive  data types operations
	int sum = employees.stream()
	        .mapToInt(e -> e.getId())
	        .sum();
	System.out.println(sum);
	
	double avg = employees.stream()
	        .mapToDouble(e -> e.getSalary())
	        .average()
	        .orElse(0);
	System.out.println(avg);
	
	int min = employees.stream()
	        .mapToInt(e -> e.getAge())
	        .min()
	        .orElse(0);
	System.out.println(min);
	
	
	double max = employees.stream()
	        .mapToDouble(e -> e.getSalary())
	        .max()
	        .orElse(0);
	System.out.println(max);
	
	long count = employees.stream()
	        .mapToDouble(e -> e.getSalary())
	        .count();
	System.out.println(count);

	

		//mostly asked interview questions 
	
		//find duplicate elements
	List<Integer> elements =Arrays.asList(1,2,3,1,4,2,3,5,1,1);
 
	List<Character> words = Arrays.asList('A','B','A','C','D','A');
	
Set<Character>duplicates =words.stream()
                       .filter(i ->Collections.frequency(words,i)>1)
                       .collect(Collectors.toSet());

         System.out.println(duplicates);
	
       
         //Count character frequency
         
         String str = "java";

         Map<Character, Long> countCharFreq =
             str.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
         System.out.println(countCharFreq);
         
       //names which are starts with "A"
         
         List<String> name = Arrays.asList("Anusha","Anushka","Samantha","Isha","Amrutha","Lasya","Ananya","Abhi","Vihan Krishna");
         
         
         List<String> startsWithA = name.stream()
                 .filter(t -> t.startsWith("A"))
                 .collect(Collectors.toList());

         System.out.println(startsWithA);
         
        name.stream().filter(k -> k.startsWith("A"))
        .map(k->k+":"+k.length())
        .forEach(System.out::println);
        
        
        //even numbers -> n-> n%2 ==0
        //odd numbers -> n-> n%2 !=0
        
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        
        List<Integer> evenNum =numbers.stream()
        .filter(n-> n%2 ==0).collect(Collectors.toList());
        
        System.out.println(evenNum);
        
		
	}
	

}
