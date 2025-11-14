
public class SingleTonClass 
{
	public static void main(String[] args) {
		A a=A.getInst();
		
		A a1=A.getInst();
	}

}
