package ArrayProgram;

public class InsertAnElement 
{
	public static void main(String[] args) {
		int a[]= {12,34,54,43,21,11,87};
		
		int elem=90;
		int pos=4;
		for(int i=a.length-1;i>pos-1;i--)
		{
		 a[i]=a[i-1];   	
		}
		a[pos]=elem;
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
	}

}
