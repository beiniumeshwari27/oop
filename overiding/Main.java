package com.codegnan.oop.overiding;

public class Main {
		public static void main(String[] args) {
			System.out.println("Parent to parent");
			Parent p1=new Parent();
			p1.property();
			p1.marry();
			System.out.println("child to child");
			Child c1=new Child();
			c1.property();
			c1.marry();
			System.out.println("parent to child in overiding");
			Parent p2=new Child();
			p2.property();
			p2.marry();
		}

	}


