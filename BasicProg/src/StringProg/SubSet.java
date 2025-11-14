package StringProg;

public class SubSet 
{
	public static void main(String[] args) {
		String s="FUN";
		
		int len=s.length();
		int temp=(len*(len+1)/2);
		int t=0;
		String s1[]=new String[temp];
		
		for(int i=0;i<len;i++)
		{
			for(int j=i;j<len;j++)
			{
				s1[t]=s.substring(i, j+1);
				t++;
			}
		}
		
		for(int i=0;i<s1.length;i++)
		{
			System.out.println(s1[i]);
		}
	}

}
