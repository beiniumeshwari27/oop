package com.codegnan.oop.overiding;
import java.util.Scanner;

	public class DoctorAppointment extends Appointment{
	public void schedule() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Input specialization: ");
		String specialization=sc.nextLine();
		System.out.println("Doctor appointment scheduled for "+specialization);
	}
	}


