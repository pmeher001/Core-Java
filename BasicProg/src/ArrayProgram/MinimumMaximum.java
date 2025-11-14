package ArrayProgram;

public class MinimumMaximum 
{
	public static void main(String[] args) {
		int a[]= {12,34,43,31,21,1};
		int temp=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length-1;j++)
			{
				if(a[j]<a[j+1])
				{
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[a.length-1]);
			break;
		}
	}

}
