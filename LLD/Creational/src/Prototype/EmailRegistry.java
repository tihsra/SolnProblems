package Prototype;

import java.util.HashMap;

public class EmailRegistry {
	
	public static final HashMap<String, IEmailTemplate> registery = new HashMap<>();
	
	static {
		
		registery.put("welcome", null);
		registery.put("goodbye", null);
		
	}
	
	public static IEmailTemplate get(String type) {
		
		return registery.get(type).copy();
		
	}

}
