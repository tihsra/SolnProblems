package Proxy;

import java.util.HashMap;

public class RealVideoPlayerProxy implements VideoPlayer {
	
	private RealVideoPlayer player;
	
	private final HashMap<String, String> video = new HashMap<>();
	
	private final HashMap<String, String> audio = new HashMap<>();

	@Override
	public String playVideo(String url) {
		
		if(!video.containsKey(url)) {
			if(player==null) {
				player = new RealVideoPlayer();
			}
			video.put(url,player.playVideo(url));
		}
		
		return video.get(url);

	}

	@Override
	public String playAudioOnly(String url) {
		
		if(!audio.containsKey(url)) {
			if(player==null) {
				player = new RealVideoPlayer();
			}
			audio.put(url,player.playAudioOnly(url));
		}
		
		return audio.get(url);

	}

}
