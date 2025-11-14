import java.util.Comparator;

public class MyComparator implements Comparator
{

	@Override
	public int compare(Object ob1, Object ob2) 
	{
		Integer I1=(Integer)ob1;
		Integer I2=(Integer)ob2;
		
		return I2.compareTo(I1);
	}


}
