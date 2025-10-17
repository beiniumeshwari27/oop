package com.codegnan.oop.overiding;
	public class Rectangle extends Figure{
	public Rectangle(double a,double b) {
		super(a,b);
	}
	public double area() {
		System.out.println("Inside area for rectangle");
		return dim1*dim2;
	}
	}


