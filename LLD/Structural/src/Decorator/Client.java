package Decorator;

public class Client {

	public static void main(String[] args) {
	
		PizzaBase pizza = new Backon(new MargeritaPizza(50));
		
		System.out.println(pizza.calculatePrice());
		System.out.println(pizza.printIngredients());
		
		

	}

}
