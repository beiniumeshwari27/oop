package com.codegnan.oop.overloading;

public class Child extends Parent {
	int x=20;
	public Child() {
		super();
		System.out.println("Child constructor");
	
	}
	public void display() {
		super.display();
		System.out.println("child x"+x);
		System.out.println("parent x:"+super.x);
	}

}


