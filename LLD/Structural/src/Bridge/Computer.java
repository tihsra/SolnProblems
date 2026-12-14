package Bridge;

public class Computer extends Device {

	Computer(PlayQuality quality) {
		super(quality);
	}
	
	@Override
	void play() {
		System.out.println("Playing on Computer device");
		quality.play();
	}

}
