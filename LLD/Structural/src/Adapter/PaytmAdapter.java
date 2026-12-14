package Adapter;

public class PaytmAdapter implements GatewayAdapter {
	
	private final Paytm obj;
	
	PaytmAdapter(){
		this.obj = new Paytm();
		
	}

	public void processPayment() {
		
		obj.processPayment();

	}

}
