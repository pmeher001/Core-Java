package Sorting;

public class LInearSearch 
{
	public static void main(String[] args) {
		int a[]= {12,34,43,32,11};
		int temp=0;
		int item=101;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==item)
			{
				System.out.println("Element is present index number"+i);
				temp=1;
			}
						
		}
		if(temp==0)
		{
			System.out.println("Not Present");
		}
	}

}
