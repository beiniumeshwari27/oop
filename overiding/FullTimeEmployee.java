package com.codegnan.oop.overiding;
public class FullTimeEmployee extends Employee {
		double monthlysalary;
	public FullTimeEmployee(String name,double monthlysalary) {
		super(name);
		this.monthlysalary=monthlysalary;
	}
	@Override
	public double calculateSalary() {
		return monthlysalary ;
	}
		
	}


