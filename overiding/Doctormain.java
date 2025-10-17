package com.codegnan.oop.overiding;

public class Doctormain {
		public static void main(String[] args) {
			Appointment d=new Appointment();
			d.schedule();
			Appointment d1=new DoctorAppointment();
			d1.schedule();
			Appointment d2=new DentistAppointment();
			d2.schedule();

		}

	}


