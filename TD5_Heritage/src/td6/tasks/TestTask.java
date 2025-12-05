package td6.tasks; 

public class TestTask{
	public static void main(String[] args) {
		TaskRunner tr = new TaskRunner();
	ConsoleTaskListener listner = new ConsoleTaskListener();
	tr.run(listner);
	}
}