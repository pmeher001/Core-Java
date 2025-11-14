package ArrayProgram;

public class FindMissingNumber 
{
	public static void main(String[] args) {
		
		int a[]= {1,3,4,5,6};
		int n=a.length+1;
		
		int mislen=n*(n+1)/2;
		System.out.println("missing number is");
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
			
		}
		System.out.println(mislen-sum);
		
	}

}
