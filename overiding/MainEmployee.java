package com.codegnan.oop.overiding;
	public class MainEmployee {

		public static void main(String[] args) {
			Employee e1=new FullTimeEmployee("Prajwal",60000);
			System.out.println("salary for FullTimeEmployee: "+e1.calculateSalary());
			Employee e2=new PartTimeEployee("Amrutha",1800,4);
			System.out.println("salary for PartTimeEployee: "+e2.calculateSalary());
			Employee e3=new ContractEmployee("jessy",60000);
			System.out.println("salary for ContractEmployee: "+e3.calculateSalary());
		}

	}


