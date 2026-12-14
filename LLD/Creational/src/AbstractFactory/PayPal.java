package AbstractFactory;

public class PayPal implements PaymentGateway {
	
	public void processPayment() {
		
		System.out.println("Paypal processing payment");

	}

}
