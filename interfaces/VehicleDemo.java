package com.codegnan.oop.interfaces;

public class VehicleDemo {

	public static void main(String[] args) {
		Vehicle car=new  Car();
		Vehicle motorCycle=new Motorcycle();
		System.out.println("=====Car OPerations===========");
		car.start();
		car.accelerate();
		car.accelerate();
		car.accelerate();
		car.accelerate();
		car.accelerate();
		car.accelerate();
		car.brake();
		car.brake();
		car.brake();
		car.stop();
		System.out.println("Motorcycle operations");
		motorCycle.start();
		motorCycle.accelerate();
		motorCycle.accelerate();
		motorCycle.accelerate();
		motorCycle.accelerate();
		motorCycle.brake();
		motorCycle.stop();

	}

}
