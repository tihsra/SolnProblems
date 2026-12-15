package Visitor;

public class Client {

	public static void main(String[] args) {
		
		TraditionalProduct traditionalProduct = new TraditionalProduct("Pen","X2X8Y3G5");
		
		traditionalProduct.accept(new SupportProvider());
		traditionalProduct.accept(new DeliveryProvider());
		
		DigitalProduct DigitalProduct = new DigitalProduct("Pencil","O2T3Y5O1");
		
		DigitalProduct.accept(new SupportProvider());
		DigitalProduct.accept(new DeliveryProvider());

	}

}
