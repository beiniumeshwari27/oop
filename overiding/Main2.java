package com.codegnan.oop.overiding;

public class Main2 {

		public static void main(String[] args) {
			Employee2 emp1=new Employee2("ramu",40000);
			emp1.calculateSalary();
			Manager2 m2=new Manager2("mali", 50000);
			m2.calculateSalary(10000);
			m2.calculateSalary(10000,5000);
			
		}

	}


