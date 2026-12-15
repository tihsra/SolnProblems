package Command;

public class TvOffCommand implements Command {
	
	private Tv tv;
	
	TvOffCommand(Tv tv){
		this.tv = tv;
	}
	
	@Override
	public void execute() {
		tv.off();

	}

	@Override
	public void undo() {
		tv.on();
	}

}
