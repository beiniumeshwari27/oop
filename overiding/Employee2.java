package com.codegnan.oop.overiding;
	public class Employee2 {
	String name;
	double basicSalary;
	public Employee2(String name,double basicSalary) {
		this.name=name;
		this.basicSalary=basicSalary;
	}
	public void calculateSalary() {
		System.out.println("Basic salary: "+basicSalary);
	}
	}


