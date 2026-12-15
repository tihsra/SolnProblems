package State;

public class OrderShipped implements OrderState {

	@Override
	public void nextState(OrderContext context) {
		System.out.println("Setting the state to delivered");
		context.setState(new OrderDelivered());
	}

	@Override
	public void getState() {
		System.out.println("Order status is shipped");
	}

	@Override
	public void cancel(OrderContext context) {
		System.out.println("the order cannot be cancelled");
	}

}
