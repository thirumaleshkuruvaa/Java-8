package com.StreamApi;


import java.util.*;
import java.util.stream.*;



public class StreamOperationsOne {
public static void main(String[] args) {
	
	ArrayList<Employe> employees =StreamApiDemo.getAllEmployees();
	 
	// old way (before Stream API)
	//  Manual filtering using loop
	/*
	ArrayList<Employe> empwith50kSalary = new ArrayList();
	for (Employe employee : allEmployees) {
	    if (employee.getSalary() >= 50000) {
	        empwith50kSalary.add(employee);
	    }
	}
	System.out.println(empwith50kSalary);
	*/


	// Common Intermediate Operations (do NOT produce result, return stream)
	// filter() → select elements
	// map() → transform elements
	// sorted() → sort elements
	// distinct() → remove duplicates
	// limit() → take first N elements
	// skip() → skip first N elements


	// Common Terminal Operations (produce final result)
	// forEach() → iterate
	// collect() → convert to collection
	// count() → count elements
	// findFirst() → first element
	// anyMatch() → any element matches
	// allMatch() → all elements match
	// reduce() → combine elements

	        // 1️ :From Collection (MOST USED)
	        List<Integer> list = Arrays.asList(1, 2, 3);
	        Stream<Integer> s1 = list.stream();  
	        // Used in 90% of real-world cases


	        // 2️:  From Array
	        Integer[] arr = {1, 2, 3};
	        Stream<Integer> s2 = Arrays.stream(arr);  
	        // Converts array → stream


	        // 3️ Using Stream.of()
	        Stream<String> s3 = Stream.of("A", "B", "C");  
	        // Quick way to create stream directly


	        // 4️ Using Stream.iterate() (Infinite Stream)
	        Stream<Integer> s4 = Stream.iterate(1, n -> n + 1)
	                                   .limit(5);  
	        // Generates sequence: 1,2,3,4,5


	        // 5️ Using Stream.generate() (Infinite Stream)
	        Stream<Double> s5 = Stream.generate(Math::random)
	                                  .limit(5);  
	        // Generates random values


	        // 6️ From Map
	        Map<Integer, String> map = new HashMap<>();
	        map.put(1, "A");
	        map.put(2, "B");

	        Stream<Integer> keys = map.keySet().stream();       // keys stream
	        Stream<String> values = map.values().stream();      // values stream
	        Stream<Map.Entry<Integer, String>> entries = map.entrySet().stream(); 
	        // key-value pairs stream


	        // 7️⃣ Primitive Streams (Performance optimized)

	        IntStream s6 = IntStream.range(1, 5);  
	        // 1,2,3,4 (no boxing, faster)

	        DoubleStream s7 = DoubleStream.of(1.1, 2.2);  
	        // stream of double values



	    

	// Print all employees (terminal operation)
	employees.stream().forEach((Employe e) -> System.out.println(e));


	// Get all employees whose salary > 50000
	List<Employe> whoSalGT50k = employees
	        .stream() // source → convert list to stream
	        .filter((Employe e) -> e.getSalary() > 50000) // filter condition
	        .toList(); // collect result

	System.out.println("Employees with salary >= 50000:" + whoSalGT50k);


	//  Get only employee names whose salary > 50000
	List<String> empNames = employees
	        .stream()
	        .filter((Employe e) -> e.getSalary() > 50000) // filter employees
	        .map((Employe e) -> e.getName()) // convert Employee → Name
	        .toList();

	System.out.println("Get all employee names who salary is greater than 50k:" + empNames);


	//  Get employee names whose age >= 30
	List<String> names = employees.stream()
	        .filter(e -> e.getAge() >= 30) // filter age
	        .map(e -> e.getName()) // extract names
	        .toList();

	System.out.println("\nEmployees with age >= 30 (Names only):" + names);


	//  Count female employees
	long femalEmployeCount = employees
	        .stream()
	        .filter((Employe e) -> e.getGender().equalsIgnoreCase("F")) // filter female
	        .count(); // count result

	System.out.println(femalEmployeCount);


	//  Count male employees
	long maleCount = employees.stream()
	        .filter(e -> e.getGender().equalsIgnoreCase("M"))
	        .count();

	System.out.println(maleCount);


	//  Print all male employee names
	employees.stream()
	        .filter((Employe e) -> e.getGender().equalsIgnoreCase("M"))
	        .forEach((Employe emp) -> System.out.println(emp.getName()));


	//  Get employees who joined after 2015 (only names)
	List<String> empWhoJoinedBefore2015 = employees.stream()
	        .filter((Employe e) -> e.getYearOfJoining() > 2015)
	        .map(e -> e.getName())
	        .toList();

	System.out.println("Get employees Names who joined before 2017:" + empWhoJoinedBefore2015);


	//  Count employees with multiple conditions
	long countwhoJoinedAfter2015 = employees.stream()
	        .filter((Employe e) -> e.getYearOfJoining() > 2015)
	        .filter(e -> e.getSalary() > 26790)
	        .filter((Employe e) -> e.getGender().equalsIgnoreCase("M"))
	        .count();

	System.out.println(countwhoJoinedAfter2015);


	//  Get employees who joined before 2017
	List<Employe> emp1 = employees.stream()
	        .filter((Employe e) -> e.getYearOfJoining() < 2017)
	        .toList();

	emp1.forEach((Employe e) -> System.out.println(e));


	//  Modify employees using map (create new objects)
	List<Employe> updatedEmployees = employees.stream()
	        .map((Employe e) -> new Employe(
	                e.getId(),
	                e.getName() + "Kuruva", // modify name
	                e.getCity(),
	                e.getSalary() + 20000, // increase salary
	                e.getAge(),
	                e.getGender(),
	                e.getYearOfJoining()
	        ))
	        .collect(java.util.stream.Collectors.toList());

	System.out.println(updatedEmployees);


	//  Convert to Map (ID → Name)
	Map<Integer, String> idWithNames =
	        employees.stream()
	                .filter(e -> e.getGender().equalsIgnoreCase("M"))
	                .filter(e -> e.getSalary() > 20210)
	                .collect(java.util.stream.Collectors.toMap(
	                        e -> e.getId(),
	                        e -> e.getName()
	                ));

	System.out.println(idWithNames);


	//  Map Name → City
	Map<String, String> namesWithCities = employees.stream()
	        .collect(Collectors.toMap(e -> e.getName(), e -> e.getCity()));

	System.out.println(namesWithCities);


	//  Joining (combine strings)
	String result = employees.stream()
	        .map(e -> e.getName() + "->" + e.getCity())
	        .collect(Collectors.joining(", "));

	System.out.println(result);


	//  Uppercase transformation
	List<String> namesAndCityWithCaps = employees.stream()
	        .map((Employe e) -> e.getName().toUpperCase() + "->" + e.getCity().toUpperCase())
	        .toList();

	System.out.println(namesAndCityWithCaps);


	//  Sort employees by salary (descending)
	List<Employe> sortedBySalaryAsc = employees.stream()
	        .sorted(Comparator.comparing((Employe e) -> e.getSalary()).reversed())
	        .toList();

	System.out.println(sortedBySalaryAsc);


	//  Sort employees by salary (ascending)
	List<Employe> sortedBySalaryDesc = employees.stream()
	        .sorted(Comparator.comparing((Employe e) -> e.getSalary()))
	        .toList();

	System.out.println(sortedBySalaryDesc);


	//  Convert sorted employees to Map (Name → Salary)
	Map<String, Double> s = employees.stream()
	        .sorted(Comparator.comparing((Employe e) -> e.getSalary()).reversed())
	        .collect(Collectors.toMap(e -> e.getName(), e -> e.getSalary()));

	System.out.println(s);


	//  Multiple field sorting
	List<Employe> multipleComparing = employees.stream()
	        .sorted(Comparator.comparing((Employe e) -> e.getCity())
	                .thenComparing((Employe e) -> e.getYearOfJoining())
	                .thenComparing(e -> e.getAge())
	                .reversed())
	        .toList();

	System.out.println(multipleComparing);


	//  Pagination using skip & limit
	int pageSize = 3;
	int pageNumber = 2;

	List<Employe> page = employees.stream()
	        .skip((pageNumber - 1) * pageSize)
	        .limit(pageSize)
	        .toList();

	System.out.println(page);


	//  Top 3 highest salary employees
	List<Employe> topThreeHighsal = employees.stream()
	        .sorted(Comparator.comparing((Employe e) -> e.getSalary()).reversed())
	        .limit(3)
	        .toList();

	System.out.println(topThreeHighsal);


	//  2nd highest salary employee
	Employe secondHighest = employees.stream()
	        .sorted(Comparator.comparing(Employe::getSalary).reversed())
	        .distinct()
	        .skip(1)
	        .findFirst()
	        .orElse(null);

	System.out.println(secondHighest);


	//  Unique cities sorted
	List<String> removeDuplicateCities = employees.stream()
	        .map(e -> e.getCity())
	        .distinct()
	        .sorted()
	        .toList();

	System.out.println(removeDuplicateCities);


	//  Max salary employee
	Employe maxEmp = employees.stream()
	        .max(Comparator.comparing(e -> e.getSalary()))
	        .orElse(null);

	System.out.println(maxEmp);


	//  Min salary employee
	Employe minEmp = employees.stream()
	        .min(Comparator.comparing(e -> e.getSalary()))
	        .orElse(null);

	System.out.println(minEmp);


	//First employee from Hyderabad
	Optional<Employe> findFirst = employees.stream()
	        .filter(e -> e.getCity().equalsIgnoreCase("Hyderabad"))
	        .findFirst();

	System.out.println(findFirst);


	//Any employee salary > 300000
	boolean anyMatch = employees.stream()
	        .anyMatch(e -> e.getSalary() > 300000);

	System.out.println(anyMatch);


	//  All employees age > 20
	boolean allMatch = employees.stream()
	        .allMatch(e -> e.getAge() > 20);

	System.out.println(allMatch);


	//  Group by city → count employees
	Map<String, Long> cityEmpCount = employees.stream()
	        .collect(Collectors.groupingBy((Employe e) -> e.getCity(), Collectors.counting()));

	System.out.println(cityEmpCount);


	//  Group by gender → average salary
	Map<String, Double> avgSalGender = employees.stream()
	        .collect(Collectors.groupingBy(
	                (Employe e) -> e.getGender(),
	                Collectors.averagingDouble((Employe e) -> e.getSalary())
	        ));

	System.out.println(avgSalGender);


	//  Sum of all salaries
	double allSumOfSalaries = employees.stream()
	        .collect(Collectors.summingDouble((e -> e.getSalary())));

	System.out.println(allSumOfSalaries);


	//  Joining names
	String joinNames = employees.stream()
	        .map((Employe e) -> e.getName())
	        .collect(Collectors.joining(","));

	System.out.println(joinNames);


	//  findAny example
	Employe e2 = employees.stream()
	        .filter(e -> e.getCity().equals("Hyderabad"))
	        .findAny()
	        .orElse(null);

	System.out.println(e2);


	//  noneMatch example
	boolean noOneFromKnl = employees.stream()
	        .noneMatch(e -> e.getCity().equalsIgnoreCase("Kurnool"));

	System.out.println(noOneFromKnl);


	//  Youngest male employee
	Employe youngest = employees.stream()
	        .filter(e -> e.getGender().equalsIgnoreCase("M"))
	        .max(Comparator.comparing(e -> e.getAge()))
	        .orElse(null);

	System.out.println(youngest);


	//  Count employees between age 25–26
	long countAge = employees.stream()
	        .filter(e -> e.getAge() >= 25 && e.getAge() <= 26)
	        .count();

	System.out.println(countAge);


	//  Group by city → count
	Map<String, Long> cityCount = employees.stream()
	        .collect(Collectors.groupingBy(e -> e.getCity(), Collectors.counting()));

	System.out.println(cityCount);


	//  Group by gender → names
	Map<String, List<String>> a = employees.stream()
	        .collect(Collectors.groupingBy(
	                e -> e.getGender(),
	                Collectors.mapping(e -> e.getName(), Collectors.toList())
	        ));

	System.out.println(a);
	



	//  Group by city → join names
	Map<String, String> result1 = employees.stream()
	        .collect(Collectors.groupingBy(
	                e -> e.getCity(),
	                Collectors.mapping(
	                        e -> e.getName(),
	                        Collectors.joining(", ")
	                )
	        ));

	System.out.println(result1);
	
	String res = employees.stream()
		    .map(e -> e.getName())
		    .collect(Collectors.joining(", ", "[","]"));
	System.out.println(res);
	
	String r = employees.stream()
		    .filter(e -> e.getCity().equals("Hyderabad"))
		    .map(e -> e.getName())
		    .collect(Collectors.joining(", " ,"[","]"));
			System.out.println(r);

			
			Map<Character, Long> freq = employees.stream()
				    .filter(e -> e.getCity().equalsIgnoreCase("Hyderabad"))
				    .findFirst()
				    .map(e -> e.getCity().toLowerCase()
				        .chars()
				        .mapToObj(c -> (char) c)
				        .collect(Collectors.groupingBy(
				            ch -> ch,
				            Collectors.counting()
				        )))
				    .orElse(null);

				System.out.println(freq);

			
						
}
}