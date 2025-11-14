package BasicProgram;

public class ReverseNumber 
{
	public static void main(String[] args) {
		int num=123;
		int rev=0;
		for(int i=1;i<=3;i++)
		{
		   int rem =num%10;
		   
		    rev=rev*10+rem;
		    num=num/10;
		   
		}
		System.out.println(rev);
	}

}
