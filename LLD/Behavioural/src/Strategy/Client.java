package Strategy;

public class Client {
	
	public static void main(String args[]) {
	
		ChooseAlgorithmicStrategy strategy = new ChooseAlgorithmicStrategy(new GraphBasedAlgorithm());
	
		strategy.resultCalculator();
	
	}

}
