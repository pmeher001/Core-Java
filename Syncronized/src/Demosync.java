
public class Demosync {
	
	public static void main(String args[]) {
		Display d=new Display();
	
		Display d2=new Display();
		
		MyThread t=new MyThread(d,"Prasant");
		MyThread t1=new MyThread(d2,"Akash");
		t1.start();
		t.start();
	}

}
