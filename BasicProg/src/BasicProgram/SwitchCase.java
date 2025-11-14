package BasicProgram;

public class SwitchCase 
{
	public static void main(String[] args) 
	{
		int num=1;
		int a=10;
		int b=12;
		switch(num)
		{
		case 1 :System.out.println("Addition"+(a+b));
		        break;
		        
		case 2 :System.out.println("Multiplication"+(a*b));
                break;
                
		case 3 :System.out.println("Substraction"+(a-b));
                break;
                
		case 4 :System.out.println("Division"+(a/b));
                break;
           
        default:System.out.println("Invalid!!");
		        
		}
		
	}

}
