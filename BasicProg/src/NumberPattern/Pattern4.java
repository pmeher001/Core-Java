package NumberPattern;

public class Pattern4 
{
	public static void main(String[] args) 
	{
		int num=8;
		for(int i=1;i<=8;i++)
		{
			for(int j=0;j<i;j++)
			{
				System.out.print(num-j);
			}
			System.out.println();
		}
	}

}
