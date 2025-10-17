package com.codegnan.oop.overloading;

public class Manager extends Employee {
	String department;
	public Manager(String name,double salary,String department) {
		this.name=name;
		this.salary=salary;
		this.department=department;
		
	}
	//overriding
	public void displayDetails() {
		System.out.println("manager details");
		System.out.println("Name"+name);
		System.out.println("Salary"+salary);
		System.out.println("department"+department);
		
		
	}

}
