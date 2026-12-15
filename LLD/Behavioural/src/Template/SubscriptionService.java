package Template;

public abstract class SubscriptionService {
	
	public final void runSubscriptionRoutine() {
		rateLimitCheck();
		validatePhone();
		checkPassword();
		identificationCheck();
		paymentProcessor();
		sendSuccessStatus();
	}
	
	
	private void rateLimitCheck() {
		System.out.println("Rerforming rate limit checks");
	}
	
	private void validatePhone() {
		System.out.println("Validating phone number");
	}
	
	private void checkPassword() {
		System.out.println("Validating the password");
	}
	
	private void sendSuccessStatus() {
		System.out.println("Sending success status message");
	}
	
	protected abstract void identificationCheck();
	protected abstract void paymentProcessor();

}
