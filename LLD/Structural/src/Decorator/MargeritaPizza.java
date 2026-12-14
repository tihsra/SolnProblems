package Decorator;

public class MargeritaPizza implements PizzaBase {

	int price;
	
	MargeritaPizza(int price){
		this.price = price;
	}
	public int calculatePrice() {
		return 60;
	}

	public String printIngredients() {
		return "The pizza contains Margeritta base";
		
	}

}
