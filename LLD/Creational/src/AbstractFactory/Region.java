package AbstractFactory;

public interface Region {
	
	PaymentGateway getPaymentGateway(String type);
	TaxationProcessor getTaxationProcessor();

}
