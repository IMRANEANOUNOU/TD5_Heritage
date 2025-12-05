package td6.tasks; 
 public class ConsoleTaskListener implements TaskListener {
 	
 	public void onStart(){
 		System.out.println("****Start***");
 	}
	public void onFinish(){
 		System.out.println("****Finish***");
	}
 }