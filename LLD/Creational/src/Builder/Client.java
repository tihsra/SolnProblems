package Builder;

public class Client {

	public static void main(String[] args) {
		
		Student student1 = Student.getBuilder()
				.setAge(0)
				.setAadharCard("nig")
				.setName("Prasana")
				.build();
		
		
	}

}
