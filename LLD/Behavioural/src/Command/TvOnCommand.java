package Command;

public class TvOnCommand implements Command {

	private Tv tv;
	
	TvOnCommand(Tv tv){
		this.tv = tv;
	}
	
	@Override
	public void execute() {
		tv.on();

	}

	@Override
	public void undo() {
		tv.off();

	}

}
