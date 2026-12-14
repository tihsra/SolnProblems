package Prototype;

public class Client {

	public static void main(String[] args) {
		
		IEmailTemplate welcome = EmailRegistry.get("welcome");
		
	}

}
