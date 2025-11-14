package CoreJava;

public class SingleTonClass 
{
	public static void main(String[] args) {
		A a=A.getInst();
		A inst = A.getInst();
		
	}

}
