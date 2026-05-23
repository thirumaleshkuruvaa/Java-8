
    	package com.StreamApi;

    	import java.util.*;

    	public class StreamApiDemo {




    	    // ==========================================================
    	    // Method to create employee data
    	    // ==========================================================
    	    public static ArrayList<Employe> getAllEmployees() {

    	     
    	        ArrayList<Employe> employees = new ArrayList<>();

    	        employees.add(new Employe(1, "Thiru", "Hyderabad", 200000, 26, "M", 2023));
    	        employees.add(new Employe(2, "Ravi", "Bangalore", 253000, 25, "M", 2021));
    	        employees.add(new Employe(3, "Suresh", "Chennai", 18000, 22, "M", 2024));
    	        employees.add(new Employe(4, "Mahesh", "Pune", 303000, 28, "M", 2020));
    	        employees.add(new Employe(5, "Kiran", "Mumbai", 22000, 24, "M", 2022));
    	        employees.add(new Employe(6, "Naresh", "Delhi", 27000, 27, "M", 2021));
    	        employees.add(new Employe(7, "Vamsi", "Hyderabad", 21000, 23, "M", 2023));
    	        employees.add(new Employe(8, "Arjun", "Bangalore", 26000, 26, "M", 2022));
    	        employees.add(new Employe(9, "Pavan", "Chennai", 139000, 29, "M", 2019));
    	        employees.add(new Employe(10, "Rahul", "Pune", 283000, 30, "M", 2018));

    	        employees.add(new Employe(11, "Sneha", "Mumbai", 24000, 22, "F", 2024));
    	        employees.add(new Employe(12, "Divya", "Delhi", 23000, 23, "F", 2023));
    	        employees.add(new Employe(13, "Nikhil", "Hyderabad", 26000, 27, "M", 2021));
    	        employees.add(new Employe(14, "Varun", "Bangalore", 21000, 24, "M", 2022));
    	        employees.add(new Employe(15, "Ajay", "Chennai", 290300, 28, "M", 2020));

    	        employees.add(new Employe(16, "Ramesh", "Pune", 31000, 26, "M", 2022));
    	        employees.add(new Employe(17, "Karthik", "Mumbai", 45000, 25, "M", 2021));
    	        employees.add(new Employe(18, "Manoj", "Delhi", 520000, 29, "M", 2019));
    	        employees.add(new Employe(19, "Deepak", "Hyderabad", 600999, 31, "M", 2017));
    	        employees.add(new Employe(20, "Anil", "Bangalore", 750000, 32, "M", 2016));

    	        return employees;
    	    }
}
    	    