
public class Display {
	
	public  synchronized void d1( String abc) {
		
		for(int i=0;i<10;i++)
		{
			System.out.println(abc);
		}
		
	}

}
