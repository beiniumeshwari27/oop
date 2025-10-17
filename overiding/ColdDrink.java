package com.codegnan.oop.overiding;

	public class ColdDrink extends FoodItem {

		public ColdDrink(String name, double basePrice) {
			super(name, basePrice);
			
		}
		@Override
		public double calculateTotalPrice() {
			
			return basePrice;
		}

		@Override
		public String getCategory() {
			
			return "Beverage";
		}

		@Override
		public int getPreparationTime() {
			
			return 2;
		}
		public void display() {
			System.out.println("Food Item: "+name);
			System.out.println("Base Price: ₹ "+basePrice);
			System.out.println("Category: "+getCategory());
			System.out.println("Preparation Time: "+getPreparationTime()+"min");
			System.out.println("Total Price: ₹"+calculateTotalPrice());
			}

	}


