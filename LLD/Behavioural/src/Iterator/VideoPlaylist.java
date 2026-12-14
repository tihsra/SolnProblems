package Iterator;

import java.util.List;
import java.util.ArrayList;

public class VideoPlaylist implements AddPlaylistIterator {
	
	String name;
	private List<Video> playlist;
	
	VideoPlaylist(String name){
		this.name = name;
		this.playlist = new ArrayList<>();
	}
	
	void addInPlaylist(Video vid) {
		this.playlist.add(vid);
	}

	@Override
	public PlaylistIterator getIteratoor() {
		return new NormalPlaylistIterator(playlist);
	}
	
}
