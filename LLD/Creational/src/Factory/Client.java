package Factory;

public class Client {

	public static void main(String[] args) {
		
		PaymentGateway obj = IndiaPaymentFactory.getPaymentGateWay(null);
		
		obj.processPayment();
	}

}
