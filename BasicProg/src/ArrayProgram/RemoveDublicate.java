package ArrayProgram;

public class RemoveDublicate 
{
	public static void main(String[] args) {
		int a[]= {12,34,54,43,11,34};
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					for(int k=i;k<a.length-1;k++)
					{
						a[k]=a[k+1];
					}
				}
			}
		}
		for(int i=0;i<a.length-1;i++)
		{
			System.out.println(a[i]);
		}
		
		
		
		
		
	}

}
