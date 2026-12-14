package AbstractFactory;

public class UsaTaxProcessor implements TaxationProcessor{

	public void calculateTax() {
		System.out.println("Calculating tax as per USA");
		
	}

	public void processTaxationPayment() {
		System.out.println("Processing tax as per USA");
		
	}

}
