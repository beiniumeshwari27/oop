package com.codegnan.oop.overloading;

public class Main01 {
	public static void main(String[] args) {
			Employee1 emp1=new Employee1("ramu",40000);
			emp1.calculateSalary();
			Manager1 m2=new Manager1("ali", 50000);
			m2.calculateSalary(10000);
			m2.calculateSalary(10000,5000);
			
		}

	}


	
	


