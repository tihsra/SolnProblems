package Visitor;

public class TraditionalProduct implements Product {
	
	String name;
	String productId;
	
	TraditionalProduct(String name, String productId){
		this.name = name;
		this.productId = productId;
	}

	@Override
	public void accept(VisitorMethod method) {
		method.visit(this);
	}

}
