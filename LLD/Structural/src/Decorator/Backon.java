package Decorator;

public class Backon implements PizzaBase {
	
	private final PizzaBase base;
	
	Backon(PizzaBase base){
		this.base = base;
	}

	public int calculatePrice() {
		
		return base.calculatePrice()+60;

	}

	public String printIngredients() {
		
		return base.printIngredients()+" with backon";

	}

}
