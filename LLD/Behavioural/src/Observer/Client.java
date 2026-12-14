package Observer;

public class Client {
	
	public static void main(String args[]) {
		YoutubeChannel channel = new YoutubeChannel();
		
		channel.subscribe(new EmailObserver());
		channel.subscribe(new SmsObserver());
		
		channel.uploadVideo("Tarak mehta S2E5");
	}

}
