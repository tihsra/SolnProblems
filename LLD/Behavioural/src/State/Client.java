package State;

public class Client {

	public static void main(String[] args) {
		
		OrderContext context = new OrderContext();
		
		context.getState();
		context.nextState();
		context.getState();
		context.nextState();
		context.getState();
		context.nextState();
		context.getState();
		context.nextState();
		context.cancel();
	}

}
