
public class PrivateConstructor 
{
	private PrivateConstructor()
	{
		System.out.println("Hello Comstructor!!");
	}
	
	public void m1()
	{
		System.out.println("M1 Method!!");
	}
	
	public static PrivateConstructor getInst()
	{
		return new PrivateConstructor();
		
	}
	public static void main(String[] args) {
		PrivateConstructor p=new PrivateConstructor();
		PrivateConstructor p1=new PrivateConstructor();
	}

}
