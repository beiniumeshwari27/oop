package com.codegnan.oop.interfaces;
import java.util.Scanner;
public class CheckPassword {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter password");
		String password=scanner.nextLine();
		PasswordChecker checker=new SimplePasswordChecker();
		System.out.println(checker.checkLength(password));
		System.out.println(checker.checkComplexity(password));
		
	}

}
