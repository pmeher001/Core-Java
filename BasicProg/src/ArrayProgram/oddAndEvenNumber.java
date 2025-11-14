package ArrayProgram;

public class oddAndEvenNumber 
{
	public static void main(String[] args) {
		int a[]= {12,34,54,33,31};
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				System.out.println("Even number is");
				System.out.println(a[i]);
			}
			else
			{
				System.out.println("Odd number is");
				System.out.println(a[i]);
			}
		}
	}

}
