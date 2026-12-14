package Flyweight;

import java.util.HashMap;

public class TreeFlyWeightFactory {
	
	private static final HashMap<String, TreeFlyWeight> factory = new HashMap<>();
	
	public static TreeFlyWeight getFlyWeight(String name, String color, String texture) {
		String hash = name+"$"+color+"$"+texture;
		if(factory.containsKey(hash)) {
			System.out.println("Hit");
		}
		else {
			System.out.println("Miss");
			factory.put(hash, new TreeFlyWeight(name,color,texture));
		}
		return factory.get(hash);
	}

}
