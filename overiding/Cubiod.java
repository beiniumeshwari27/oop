package com.codegnan.oop.overiding;
	import java.util.Scanner;

	public class Cubiod extends Shape {
		public void CalculateVolume() {
			Scanner sc=new Scanner(System.in);
			System.out.println("height of the cubiod : ");
			double height=sc.nextDouble();
			System.out.println("width of the cubiod : ");
			double width=sc.nextDouble();
			System.out.println("length of the cubiod : ");
			double length=sc.nextDouble();
			double volume=height*width*length;
			System.out.printf("Volume of cubiod is :%.2f ",volume);

		}
	}


