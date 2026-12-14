package Composite;

public class Client {

	public static void main(String[] args) {
		ProductBundle phoneKit = new ProductBundle();
		phoneKit.add(new Product(500));
		phoneKit.add(new Product(50));

		ProductBundle cart = new ProductBundle();
		cart.add(new Product(100));
		cart.add(phoneKit);              

		System.out.println(cart.calculatePrice());  
	}
}
