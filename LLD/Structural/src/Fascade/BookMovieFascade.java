package Fascade;

public class BookMovieFascade {
	
	private SearchMovie search;
	private BookMovieTicket book;
	private TicketPayment payment;
	private NotifyUser notify;
	
	BookMovieFascade(){
		this.search = new SearchMovie();
		this.book = new BookMovieTicket();
		this.payment = new TicketPayment();
		this.notify = new NotifyUser();
	}
	
	void bookTicket(String name) {
		search.search(name);
		book.book(name);
		payment.processPayment(name);
		notify.sendNotification(name);
	}

}
