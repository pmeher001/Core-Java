
public class ThraedDemo {

	public static void main(String[] args)  {
		
		MyThread.mt= Thread.currentThread();
		MyThread t =new MyThread();
		t.start();
		
		for(int i=0;i<5;i++) {
			System.out.println("Main Thread");
		}
		

	}

}
