package Factory;

public class IndiaPaymentFactory {
	
	public static PaymentGateway getPaymentGateWay(String type) {
		switch(type) {
			case "Bharat":
				return new BharatPay();
			case "Razor":
				return new Razorpay();
			default:
				throw new IllegalArgumentException("The payment gateway of type "+type+" doesn't exist.");
		}
	}

}
