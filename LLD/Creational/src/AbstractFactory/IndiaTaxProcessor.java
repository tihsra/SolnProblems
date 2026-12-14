package AbstractFactory;

public class IndiaTaxProcessor implements TaxationProcessor{

	public void calculateTax() {
		System.out.println("Calculating tax as per India");
		
	}

	public void processTaxationPayment() {
		System.out.println("Processing tax as per India");
		
	}

}
