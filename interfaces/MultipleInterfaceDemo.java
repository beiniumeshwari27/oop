package com.codegnan.oop.interfaces;

public class MultipleInterfaceDemo {

	public static void main(String[] args) {
		
		Human human=new Human("uma");
		Robot robot=new Robot("R2D2");
		System.out.println("============HumanDialy Routine=======");
		human.showStatus();
		human.takeBreak();
		human.eat();
		human.digest();
		human.work();
		human.sleep();
		human.wakeUp();
		human.showStatus();
		System.out.println("robotOperation");
		robot.work();
		robot.work();
		robot.work();
		robot.work();
		robot.takeBreak();
		robot.charge();
		robot.work();
		

	}

}
