package com.StreamApi;


public class Employe {

    private int id;
    private String name;
    private String city;
    private double salary;
    private int age;
    private String gender;
    private int yearOfJoining;

    public Employe(int id, String name, String city, double salary, int age, String gender, int yearOfJoining) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.salary = salary;
        this.age = age;
        this.gender = gender;
        this.yearOfJoining = yearOfJoining;
    }

    public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setYearOfJoining(int yearOfJoining) {
		this.yearOfJoining = yearOfJoining;
	}

	public int getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public double getSalary() { return salary; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public int getYearOfJoining() { return yearOfJoining; }

    @Override
    public String toString() {
        return "Employe{id=" + id + ", name=" + name + ", city=" + city +
               ", salary=" + salary + ", age=" + age +
               ", gender=" + gender + ", yearOfJoining=" + yearOfJoining + "}";
    }

    
}