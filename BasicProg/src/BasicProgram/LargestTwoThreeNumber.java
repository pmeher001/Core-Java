package BasicProgram;

public class LargestTwoThreeNumber 
{
	public static void main(String[] args) 
	{
		int a=10;
		int b=11;
		int c=13;
		if((a>b)&&(a>c))
		{
			System.out.println(a);
		}
		else if((b>a)&&(b>c))
		{
		   System.out.println(b);	
		}
		else if((c>a)&&(c>b))
		{
			System.out.println(c);
		}
		else
		{
			System.out.println("Equal");
		}
		
	} 
	

}
