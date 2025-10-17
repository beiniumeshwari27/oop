package com.codegnan.oop.overiding;

	public class Triangle extends Figure {
	public Triangle(double a,double b) {
		super(a,b);
	}
	public double area() {
		System.out.println("Inside area for Triangle");
		return 0.5*dim1*dim2;//or (dim1*dim2)/2
	}
	}


