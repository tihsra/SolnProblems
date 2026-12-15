package ChainOfResponsability;

public class Client {

	public static void main(String[] args) {
		
		SupportHandler general = new GeneralSupport();
		SupportHandler technical = new TechnicalSupport();
		SupportHandler delivery = new DeliverySupport();

		general.setNextHandler(technical);
		technical.setNextHandler(delivery);
		
		general.handler("general");
		general.handler("delivery");
		general.handler("shit");
	}

}
