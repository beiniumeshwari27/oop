package com.codegnan.oop.overiding;
	public class MainFood {

		public static void main(String[] args) {
			FoodItem item1 = new pizza("Farmhouse", 300, "Large");
			item1.display();
			FoodItem item2 = new ChickenBurger("Grilled Chicken Burger", 180);
			item2.display();
			FoodItem item3 = new ColdDrink("Pepsi", 50);
			item3.display();
			FoodItem item4 = new pizza("Paneer Tikka", 280, "Medium");
			item4.display();
			FoodItem item5 = new ChickenBurger("Zinger Burger", 200);
			item5.display();
			FoodItem item6 = new ColdDrink("Sprite", 60);
			item6.display();
			
		}

	}


