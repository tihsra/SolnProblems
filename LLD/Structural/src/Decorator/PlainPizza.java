package Decorator;

public class PlainPizza implements PizzaBase {

	int price;
	
	PlainPizza(int price){
		this.price = price;
	}
	public int calculatePrice() {
		return 40;

	}
	public String printIngredients() {
		return "The pizza contains Plain base";

	}

}
