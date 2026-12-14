package Proxy;

public class RealVideoPlayer implements VideoPlayer {

	@Override
	public String playVideo(String url) {
		System.out.println("Playing Video with url "+url);
		return "Video for url "+url;

	}

	@Override
	public String playAudioOnly(String url) {
		System.out.println("Playing Audio with url "+url);
		return "Audio for url "+url;
	}

}
