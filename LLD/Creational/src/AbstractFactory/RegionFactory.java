package AbstractFactory;

public class RegionFactory {
	
	public static Region getRegionFactory(String type) {
		
		switch(type) {
			case "India":
				return new IndiaRegion();
			case "Usa":
				return new UsaRegion();
			default:
				throw new IllegalArgumentException("The Region of type "+type+" doesn't exist");
		}
		
	}
	
}
