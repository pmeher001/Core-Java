
public class MyThread extends Thread{
	Display d;
	String s;
	MyThread(Display d,String s){
		this.s=s;
		this.d=d;
		
	}
	
	
	public void run() {
		d.d1(s);
	}
	

}
