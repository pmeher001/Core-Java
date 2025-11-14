import java.util.TreeSet;

public class TreeSet1 
{
	public static void main(String[] args) {
		TreeSet<Integer> t=new TreeSet<Integer>(new MyComparator());
		t.add(1);
		t.add(3);
		t.add(114);
		t.add(5);
		t.add(111);
		System.out.println(t);
		
		
	}

}
