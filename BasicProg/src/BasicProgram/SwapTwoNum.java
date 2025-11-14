package BasicProgram;

public class SwapTwoNum 
{
	public static void main(String[] args) 
	{
		int a=10;
		int b=11;
		/*
		int c;
		c=b;//11
		b=a;//10
		a=c;//11
		System.out.println(a);
		System.out.println(b);
		*/
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a);
		System.out.println(b);
	}

}
