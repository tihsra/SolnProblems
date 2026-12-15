package ChainOfResponsability;

public class TechnicalSupport extends SupportHandler {

	@Override
	public void handler(String type) {
		
		if(type=="technical") {
			System.out.println("Technical support is handeling the request");
			return;
		}
		
		this.nextHandler.handler(type);

	}

}
