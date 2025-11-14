package CoreJava;

public class PrivateConst 
{

	private PrivateConst()
	{
		System.out.println("Private Constructor");
	}
	public void Hello()
	{
		System.out.println("Hello");
	}
	public  static PrivateConst getInst()
	{
		return new PrivateConst();
	}

}
