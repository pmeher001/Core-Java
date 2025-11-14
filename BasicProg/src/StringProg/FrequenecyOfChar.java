package StringProg;

public class FrequenecyOfChar 
{
	public static void main(String[] args) {
		String s="Hello How Are You";
	
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			System.out.println(i+"index number:"+ch[i]);
		}
	}

}
