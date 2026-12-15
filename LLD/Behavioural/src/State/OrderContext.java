package State;

public class OrderContext {
	
	private OrderState state;
	
	OrderContext(){
		this.state = new OrderPlaced();
	}
	
	void setState(OrderState state) {
		this.state = state;
	}
	
	public void nextState() {
		state.nextState(this);
	}

	public void getState() {
		state.getState();
	}

	public void cancel() {
		state.cancel(this);
	}

}
