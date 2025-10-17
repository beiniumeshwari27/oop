package com.codegnan.oop.overiding;
import java.util.Scanner;
public class DentistAppointment extends Appointment{
	public void schedule() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Input Dental procedure: ");
		String procedure=sc.nextLine();
		System.out.println("Dentist appointment scheduled for "+procedure);
		
	}
}


