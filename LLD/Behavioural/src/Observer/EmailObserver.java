package Observer;

public class EmailObserver implements Observer {

	@Override
	public void update(int i) {
		System.out.println("Email Observer at queue position "+i+" notified");

	}

}
