package Proxy;

public class Client {

	public static void main(String[] args) {
		
		VideoPlayer player = new RealVideoPlayerProxy();
		
		System.out.println(player.playAudioOnly("hey jude"));
		
		System.out.println(player.playVideo("nothing else matter"));
		

	}

}
