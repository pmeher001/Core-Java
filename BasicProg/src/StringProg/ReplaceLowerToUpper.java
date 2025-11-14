package StringProg;

public class ReplaceLowerToUpper 
{
	public static void main(String[] args) {
		
		String s1="Hello How Are You";
		StringBuffer temp=new StringBuffer();
		for(char c:s1.toCharArray()) {
			if(Character.isUpperCase(c)) {
				temp.append(Character.toLowerCase(c));
			}
			
			else if(Character.isLowerCase(c)) {
				temp.append(Character.toUpperCase(c));
			}
		}
		System.out.println(temp.toString());
		
	}

}
