package State;

public class OrderPacking implements OrderState {

	@Override
	public void nextState(OrderContext context) {
		System.out.println("Setting the state to shipped");
		context.setState(new OrderShipped());
	}

	@Override
	public void getState() {
		System.out.println("Order status is packing");
	}

	@Override
	public void cancel(OrderContext context) {
		System.out.println("Setting the state to cancelled");
		context.setState(new OrderCancelled());
	}

}
