package CoreJava;

import java.util.TreeSet;
@SuppressWarnings("unchecked")
public class TreeSetComparator 
{
	public static void main(String[] args) {
		TreeSet t=new TreeSet(new MyComparator());
		t.add("Hemanta");
		t.add("Prasanta");
		t.add("Rita");
		t.add("Akash");
		t.add("jacky");
		System.out.println(t);
		
		
	}

}
