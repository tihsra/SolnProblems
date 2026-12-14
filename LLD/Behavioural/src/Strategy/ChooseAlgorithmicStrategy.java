package Strategy;

public class ChooseAlgorithmicStrategy {
	
	private Algorithm algo;
	
	ChooseAlgorithmicStrategy(Algorithm algo){
		this.algo = algo;
	}
	
	void changeAlgorithm(Algorithm algo) {
		this.algo = algo;
	}
	
	void resultCalculator() {
		algo.traverse();
		algo.printResult();;
	}

}
