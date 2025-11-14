package multiThreading;

public class Mainjava {
	
	public static void main(String args[] ) throws InterruptedException {

		MyThread.mt=Thread.currentThread();
		MyThread t=new MyThread();
		t.start();
		
		for(int i=0;i<10;i++) {
			t.join();
			System.out.println("Main Thread");
		}
	}

}
