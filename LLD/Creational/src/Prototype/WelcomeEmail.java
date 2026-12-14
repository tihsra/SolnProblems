package Prototype;

public class WelcomeEmail implements IEmailTemplate {
	
	private String userId;
	private String userName;
	private String plan;
	private int age;
	

	private WelcomeEmail(WelcomeEmail prototype) {
		this.userId = prototype.userId;
		this.userName = prototype.userName;
		this.plan = prototype.plan;
		this.age = prototype.age;
	}


	public WelcomeEmail copy() {
		return new WelcomeEmail(this);
	}
	
	
	

}
