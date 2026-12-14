package Adapter;

public class Client {

	public static void main(String[] args) {
		
		GatewayAdapter obj = new PaytmAdapter();
		
		obj.processPayment();

	}

}
