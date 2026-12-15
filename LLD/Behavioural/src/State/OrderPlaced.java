package State;

public class OrderPlaced implements OrderState {

	@Override
	public void nextState(OrderContext context) {
		System.out.println("Setting the state to packing");
		context.setState(new OrderPacking());
	}

	@Override
	public void getState() {
		System.out.println("Order status is placed");
	}

	@Override
	public void cancel(OrderContext context) {
		System.out.println("Setting the state to cancelled");
		context.setState(new OrderCancelled());
	}

}
