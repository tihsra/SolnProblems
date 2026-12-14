package Bridge;

public abstract class Device {
	
	protected PlayQuality quality;
	
	Device(PlayQuality quality){
		this.quality = quality;
	}
	
	abstract void play();

}
