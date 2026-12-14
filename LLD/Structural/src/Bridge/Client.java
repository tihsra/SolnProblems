package Bridge;

public class Client {
	public static void main(String[] args) {
		Device device = new Computer(new SdQuality());
		device.play();
	}
}
