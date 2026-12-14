package Bridge;

public class Mobile extends Device{

	Mobile(PlayQuality quality) {
		super(quality);
	}
	
	void play() {
		System.out.println("Playing on Mobile device");
		quality.play();
	}
	
}
