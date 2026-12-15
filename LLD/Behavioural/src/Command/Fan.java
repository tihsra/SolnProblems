package Command;

public class Fan implements Appliance {

	@Override
	public void on() {
		System.out.println("Turing the Fan on");

	}

	@Override
	public void off() {
		System.out.println("Turing the Fan off");

	}

}
