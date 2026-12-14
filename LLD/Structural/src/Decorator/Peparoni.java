package Decorator;

public class Peparoni implements PizzaBase {
	
	private final PizzaBase base;
	
	Peparoni(PizzaBase base){
		this.base = base;
	}

	public int calculatePrice() {
		
		return base.calculatePrice()+50;

	}

	public String printIngredients() {
		
		return base.printIngredients()+" with peparoni";

	}

}
