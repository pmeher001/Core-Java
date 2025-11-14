package BasicProgram;

public class PrimeNumber 
{
	public static void main(String[] args) 
	{
		int num=17;
		int temp=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				temp++;
			}
		}
		if(temp==2)
		{
			System.out.println("prime Number");
		}
		else
		{
			System.out.println("Not a Prime Number");
		}
		
	}

}
