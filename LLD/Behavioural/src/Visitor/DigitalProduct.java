package Visitor;

public class DigitalProduct implements Product {
	
	String name;
	String productId;
	
	DigitalProduct(String name, String productId){
		this.name = name;
		this.productId = productId;
	}

	@Override
	public void accept(VisitorMethod method) {
		method.visit(this);
	}

}
