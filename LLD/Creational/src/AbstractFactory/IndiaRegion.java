package AbstractFactory;

public class IndiaRegion implements Region {

	public PaymentGateway getPaymentGateway(String type) {
		
		switch(type) {
			case "Razor":
				return new RazorPay();
			case "Bharat":
				return new BharatPe();
			default:
				throw new IllegalArgumentException("The gateway of type "+type+" doesn't exist");
		}
		
	}

	public TaxationProcessor getTaxationProcessor() {

		return new IndiaTaxProcessor();
		
	}

}
