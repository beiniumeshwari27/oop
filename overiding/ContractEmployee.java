package com.codegnan.oop.overiding;
	public class ContractEmployee extends Employee {
		public ContractEmployee(String name,double contractamount) {
			super(name);
			this.contractamount=contractamount;
		}

		double contractamount;

		@Override
		public double calculateSalary() {
			
			return contractamount;
		}

	}


