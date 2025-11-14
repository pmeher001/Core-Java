package StringProg;

public class VowelAndCOnsonent 
{
	public static void main(String[] args) {
		String s="Hello How Are You";
		
		char[] ch = s.toCharArray();
		int count=0;
		int temp=0;
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]=='a'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u')
			{
				count++;
			}
			else if(ch[i]!=' ')
			{
				temp++;
			}
		}
		System.out.println("Vowel is "+count);
		System.out.println(temp);
	}

}
