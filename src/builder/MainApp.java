package builder;

import builder.Meal.Builder;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Meal meal1=new Builder(Burger.ALOOTIKKI).drink(Drink.PEPSI).fries(Fries.SALTED).build();
		
		System.out.println(meal1.toString());
		
		Meal meal2=new Builder(Burger.VEG).drink(Drink.THUMBSUP).build();
		
		System.out.println(meal2.toString());
	}

}
