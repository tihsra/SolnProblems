package ChainOfResponsability;

public class DeliverySupport extends SupportHandler {

	@Override
	public void handler(String type) {
		
		if(type=="delivery") {
			System.out.println("Delivery support is handeling the request");
			return;
		}
		else {
			System.out.println("All level of support are exhausted");
		}

	}

}
