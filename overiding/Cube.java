package com.codegnan.oop.overiding;
import java.util.Scanner;
public class Cube extends Shape{
	double side;
	public void CalculateVolume() {
		Scanner sc=new Scanner(System.in);
		System.out.println("side of the cube : ");
		side=sc.nextDouble();
		double volume=Math.pow(side,3);//or side*side*side
		System.out.printf("Volume of cube :%.2f\n ",volume);
	}
	}


