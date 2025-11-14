package ArrayProgram;

public class TwoArrayAreEqualorNot 
{
	public static void main(String[] args) {
		int a[]= {12,54,44,33};
		int b[]= {90,67,87,6};
		
		int alen=a.length;
		int blen=b.length;
		
		if(alen==blen)
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not equal");
		}
	}

}
