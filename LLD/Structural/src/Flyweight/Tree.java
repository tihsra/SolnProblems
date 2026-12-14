package Flyweight;

public class Tree {
	
	int posX;
	int posY;
	TreeFlyWeight obj;
	
	Tree(int posX, int posY, String name, String color, String texture){
		this.posX = posX;
		this.posY = posY;
		this.obj = TreeFlyWeightFactory.getFlyWeight(name,color,texture);
		
	}
	
	void printDetail() {
		System.out.println(this.posX+" "+this.posY+" "+this.obj);
	}

}
