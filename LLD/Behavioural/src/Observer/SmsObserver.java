package Observer;

public class SmsObserver implements Observer {

	@Override
	public void update(int i) {
		
		System.out.println("Sms Observer at queue position "+i+" notified");

	}

}
