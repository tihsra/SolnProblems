package Flyweight;

public class Client {

	public static void main(String[] args) {
		
		Tree obj = new Tree(10,20,"Peepal","Green","Rough");
		
		obj.printDetail();
		
		Tree obj2 = new Tree(1,2,"Peepal","Green","Rough");

		obj2.printDetail();
	}

}
