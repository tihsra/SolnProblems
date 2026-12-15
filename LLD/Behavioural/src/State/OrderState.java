package State;

public interface OrderState {
	void nextState(OrderContext context);
	void getState();
	void cancel(OrderContext context);
}
