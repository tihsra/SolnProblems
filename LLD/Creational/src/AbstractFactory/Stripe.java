package AbstractFactory;

public class Stripe implements PaymentGateway {

	public void processPayment() {
		
		System.out.println("Stripe processing payment");

	}

}
