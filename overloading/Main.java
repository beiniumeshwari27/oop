package com.codegnan.oop.overloading;

public class Main {

	public static void main(String[] args) {
		Employee emp1=new Manager("aliec",90000,"HR");
		emp1.displayDetails();
		Employee emp2=new Developer("uma",5000,"java");
		emp2.displayDetails();

	}

}
