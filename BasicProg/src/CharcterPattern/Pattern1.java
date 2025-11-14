package CharcterPattern;

public class Pattern1 
{
	public static void main(String[] args) {
		char ch='A';
//		for(int i=0;i<5;i++)
//		{
//			for(int j=0;j<=i;j++)
//			{
//				System.out.print((char)(ch+j)+" ");
//			}
//			System.out.println();
//		}
		
		for(int i=1;i<=5;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print((char)(ch+j)+" ");
			}
			System.out.println();
		}
		
		
		
	}

}
