package BasicProgram;

public class PalindromeNumber 
{
	public static void main(String[] args) {

		
		int num=121;
		int temp=num;
		int rev=0;
		for(int i=0;i<3;i++) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		System.out.println(rev);
		if(rev==temp) {
			System.out.println("Palindrome Number ");
		}
		else {
			System.out.println("Not a Palindrome number");
		}
	
	}

}
