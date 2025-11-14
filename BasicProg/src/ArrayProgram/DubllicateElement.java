package ArrayProgram;

public class DubllicateElement 
{
	public static void main(String[] args) {
		int a[]= {12,34,43,54,42,11,12};
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++) 
			{
				if(a[j]==a[i])
				{
					System.out.println("Dublicate element is "+a[i]);
				}
			}
		}
		
	}

}
