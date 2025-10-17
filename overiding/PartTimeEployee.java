package com.codegnan.oop.overiding;
	public class PartTimeEployee extends Employee {
		
	public PartTimeEployee(String name,double hourrate,int hoursworked) {
			super(name);
			this.hourrate=hourrate;
			this.hoursworked=hoursworked;
			}
	double hourrate;
	int hoursworked;
	@Override
	public double calculateSalary() {
		return hourrate*hoursworked;
	}
	}


