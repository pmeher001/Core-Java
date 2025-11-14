package ArrayProgram;

import java.util.Scanner;

public class KthNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int a[]= {12,45,43,23,21};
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
		
		for(int j=0;j<a.length;j++)
		{
			System.out.println("Enter the kth number");
			int n=sc.nextInt();
			System.out.println("The"+n+"number is"+a[n]);
			break;
		}
		
	}
	

}
