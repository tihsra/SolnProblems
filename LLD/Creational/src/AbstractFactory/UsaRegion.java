package AbstractFactory;

public class UsaRegion implements Region {

	public PaymentGateway getPaymentGateway(String type) {
		
		switch(type) {
			case "Stripe":
				return new Stripe();
			case "Paypal":
				return new PayPal();
			default:
				throw new IllegalArgumentException("The gateway of type "+type+" doesn't exist");
		}
		
	}
	
	

	public TaxationProcessor getTaxationProcessor() {
		
		return new UsaTaxProcessor();

	}

}
