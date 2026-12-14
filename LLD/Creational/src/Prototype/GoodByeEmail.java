package Prototype;

public class GoodByeEmail implements IEmailTemplate {
	
	private String userId;
	private String userName;
	private String plan;
	private int age;
	private int payment;
	

	private GoodByeEmail(GoodByeEmail prototype) {
		this.userId = prototype.userId;
		this.userName = prototype.userName;
		this.plan = prototype.plan;
		this.age = prototype.age;
		this.payment = prototype.payment;
	}


	public GoodByeEmail copy() {
		return new GoodByeEmail(this);
	}

}

