package AbstractFactory;

public class Client {

	public static void main(String[] args) {
		
		Region obj = RegionFactory.getRegionFactory("Usa");
		
		PaymentGateway pg = obj.getPaymentGateway("Stripe");
		
		TaxationProcessor tp = obj.getTaxationProcessor();
		
		pg.processPayment();
		tp.calculateTax();

	}

}
