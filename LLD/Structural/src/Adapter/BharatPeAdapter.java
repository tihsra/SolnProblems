package Adapter;

public class BharatPeAdapter implements GatewayAdapter {
	
	private final BharatPe obj;
	
	BharatPeAdapter(){
		this.obj = new BharatPe();
		
	}
	
	@Override
	public void processPayment() {
		
		obj.paymentProcessor();

	}

}
