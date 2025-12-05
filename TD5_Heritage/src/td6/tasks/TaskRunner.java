package td6.tasks;

public class TaskRunner {
	public void run(TaskListener listener){
		listener.onStart();
		System.out.print("Loading");
		System.out.print("........");
		System.out.println("....");
		listener.onFinish();
	}
}

