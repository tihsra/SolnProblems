package Visitor;

public class DeliveryProvider implements VisitorMethod {

	@Override
	public void visit(DigitalProduct product) {
		System.out.println("Delivery provider providing support for Digital product");
	}

	@Override
	public void visit(TraditionalProduct product) {
		System.out.println("Delivery provider providing support for Traditional product");
	}

}
