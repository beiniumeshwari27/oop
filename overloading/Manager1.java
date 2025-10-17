package com.codegnan.oop.overloading;


	public class Manager1 extends Employee1 {
		
		public Manager1(String name, double basicSalary) {
			super(name, basicSalary);
		}
		double bonus;
		double allowance;
		public  void calculateSalary(double bonus) {
			basicSalary=basicSalary+bonus;
			System.out.println("Salary with Bonus:"+basicSalary);
		}
		public void calculateSalary(double bonus,double allowance) {
			basicSalary=basicSalary+bonus+allowance;
			System.out.println("Salary with Alowance:"+basicSalary);
		}

	}

	