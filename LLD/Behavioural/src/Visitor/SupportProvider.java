package Visitor;

public class SupportProvider implements VisitorMethod {

	@Override
	public void visit(DigitalProduct product) {
		System.out.println("Support provider providing support for Digital product");
	}

	@Override
	public void visit(TraditionalProduct product) {
		System.out.println("Support provider providing support for Traditional product");
	}

}
