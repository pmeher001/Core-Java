package StringProg;

public class TotalNumOfChar 
{
	public static void main(String[] args) 
	{
		
		String s="Hello hii how are you";
		char[] ch = s.toCharArray();
		int count=0;
		int temp=0;
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==' ')
			{
			count++;
			}
			else
			{
				temp++;
			}
		}
		System.out.println(count);
		System.out.println(temp);
	}

}
