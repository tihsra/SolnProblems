package Composite;

public class Product implements CartItem {
	
	int price;
	
	Product(int price){
		this.price = price;
	}
	@Override
	public int calculatePrice() {
		return this.price;
	}

}
