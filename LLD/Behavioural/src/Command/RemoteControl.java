package Command;

import java.util.Stack;

public class RemoteControl {
	
	private Command remote[];
	Stack<Command> commandStack;
	
	RemoteControl(){
		remote = new Command[4];
		commandStack = new Stack<>();
	}
	
	public void addCommand(int index, Command command) {
		if(index>3||index<0) {
			throw new ArrayIndexOutOfBoundsException("The said index is out of bounds");
		}
		remote[index] = command;
	}
	
	public void execute(int index) {
		if(index>3||index<0) {
			throw new ArrayIndexOutOfBoundsException("The said index is out of bounds");
		}
		remote[index].execute();
		commandStack.push(remote[index]);
	}
	
	public void undo(int index) {
		if(commandStack.size()<=0) {
			System.out.println("Norhing to undo");
			return;
		}
		
		commandStack.pop().undo();
	}
}
