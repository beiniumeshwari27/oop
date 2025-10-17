package com.codegnan.oop.overloading;

public class Employee1 {
	
	String name;
	double basicSalary;
	public Employee1(String name,double basicSalary) {
		this.name=name;
		this.basicSalary=basicSalary;
	}
	public void calculateSalary() {
		System.out.println("Basic salary: "+basicSalary);
	}
	}
