
public class MyThread extends Thread {
	
	static Thread mt;
	public void run() {
		for(int i=0;i<5;i++) {
			try {
				mt.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		System.out.println("Child thread");
		}
	}  

}
