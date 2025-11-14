package ArrayProgram;

public class CommonElementInThreeArray 
{
	public static void main(String[] args) {
		int a[]= {12,34,54,43,3};
		int b[]= {4,56,7,66,5,12};
		int c[]= {54,5,3,2,12};
		int temp=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<b.length;j++)
			{
				if(a[i]==b[j])
				{
					temp = a[i];
					System.out.println(temp);
				}
			}
		}
		
		for(int k=0;k<c.length;k++)
		{
			if(c[k]==temp)
			{
				System.out.println("Common Element is"+c[k]);
			}
			
		
		}
		
	}

}
