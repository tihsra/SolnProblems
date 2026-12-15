package Template;

public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SubscriptionService service = new FacebookSubscriptionService();
		
		service.runSubscriptionRoutine();
		
		service = new WhatsAppSubscriptionService();
		
		System.out.println("-----------------------------");
		
		service.runSubscriptionRoutine();

	}

}
