
public class A 
{
	public static A a;
	private A()
	{
		System.out.println("I am private constructor!!");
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
