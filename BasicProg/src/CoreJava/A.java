package CoreJava;

public class A 
{
	public static A a;
	
	private A()
	{
		System.out.println("Default Constructor");
	}
	
	public static A getInst()
	{
		if(a==null)
		{
			a=new A();
		}
		return a;
	}

}
