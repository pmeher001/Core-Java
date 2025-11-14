package ArrayProgram;

public class SecondLargest 
{
	public static void main(String[] args) {
		int a[]= {12,34,54,32,1,14};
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
			System.out.println("Second Largest is"+a[1]);
			break;
		}
		for(int j=a.length-1;j>0;j--)
		{
		System.out.println(a[4]);	
		break;
		}
		
	}

}
