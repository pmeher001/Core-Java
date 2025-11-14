package ArrayProgram;

public class DeleteAnElement 
{
	public static void main(String[] args) {
		int a[]= {12,45,76,4,3,2,11,9};
		
		int elem=4;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==elem)
			{
				for(int j=i;j<a.length-1;j++)
				{
					a[j]=a[j+1];
				}
			}
		}
		for(int k=0;k<a.length-1;k++)
		{
			System.out.println(a[k]);
		}
	}

}
