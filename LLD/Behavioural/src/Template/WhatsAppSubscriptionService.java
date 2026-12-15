package Template;

public class WhatsAppSubscriptionService extends SubscriptionService {

	@Override
	protected void identificationCheck() {
		System.out.println("Performing identification check for Whatsapp");
	}

	@Override
	protected void paymentProcessor() {
		System.out.println("Performing payment via Whatsapp's payment gateway");
	}

}
