package ArrayProgram;

public class FirstDublictae 
{
	public static void main(String[] args) {
		int a[]= {12,54,32,22,12,54};
		int temp=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					System.out.println(a[i]);
					temp=1;
				}
				if(temp==1)
				{
					break;
				}
			}
		}
		
	}

}
