package State;

public class OrderDelivered implements OrderState {

	@Override
	public void nextState(OrderContext context) {
		System.out.println("The order is delivered no next step");
	}

	@Override
	public void getState() {
		System.out.println("Order status is delivered");
	}

	@Override
	public void cancel(OrderContext context) {
		System.out.println("The order cannot be cancelled as its already delivered");
	}

}
