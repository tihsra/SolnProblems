package Iterator;

import java.util.List;

public class NormalPlaylistIterator implements PlaylistIterator {

	int position;
	List<Video> playlist;
	
	NormalPlaylistIterator(List<Video> playlist){
		this.position = 0;
		this.playlist = playlist;
	}
	
	
	@Override
	public Video next() {
		if(hasNext()) {
			position++;
			return playlist.get(position);
		}
		return null;
	}

	@Override
	public boolean hasNext() {
		if(position+1<playlist.size()) return true;
		return false;
	}

}
