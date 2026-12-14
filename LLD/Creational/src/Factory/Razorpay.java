package Factory;

public class Razorpay implements PaymentGateway {

	public void processPayment() {
		System.out.println("Razorpay Gateway is processing payment");

	}

	public void showStatus() {
		System.out.println("Razorpay Gateway is Active");

	}

}
