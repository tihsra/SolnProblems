package Observer;

import java.util.List;
import java.util.ArrayList;

public class YoutubeChannel {
	
	private List<Observer> subscribers;
	
	YoutubeChannel(){
		subscribers=new ArrayList<>();
	}

	public void subscribe(Observer subscriber){
	  subscribers.add(subscriber);
	}
	public void unSubscribe(Observer subscriber){
	  subscribers.remove(subscriber);
	}

	public void notifySubscriber(){
	  for(Observer x:subscribers){
	      x.update(1);
	  }
	}
	public void uploadVideo(String video){
	  System.out.println(video+" is uploaded on channel");
	  notifySubscriber();
	}

}
