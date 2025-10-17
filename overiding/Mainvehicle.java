package com.codegnan.oop.overiding;

public class Mainvehicle {
	public static void main(String[] args) {
			Vehicle v1=new Auto();
			System.out.println(v1.getWheels());
			Vehicle v2=new Bus();
			System.out.println(v2.getWheels());
		}

	}


