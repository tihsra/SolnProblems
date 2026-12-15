package Command;

public class Tv implements Appliance {

	@Override
	public void on() {
		System.out.println("Turing the TV on");

	}

	@Override
	public void off() {
		System.out.println("Turing the TV off");

	}

}
