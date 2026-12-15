package ChainOfResponsability;

public class GeneralSupport extends SupportHandler {

	@Override
	public void handler(String type) {
		
		if(type=="general") {
			System.out.println("General support is handeling the request");
			return;
		}
		
		this.nextHandler.handler(type);

	}

}
