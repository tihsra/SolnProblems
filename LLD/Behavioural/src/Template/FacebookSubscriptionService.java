package Template;

public class FacebookSubscriptionService extends SubscriptionService {

	@Override
	protected void identificationCheck() {
		System.out.println("Performing identification check for Facebook");
	}

	@Override
	protected void paymentProcessor() {
		System.out.println("Performing payment via Facebook's payment gateway");
	}

}
