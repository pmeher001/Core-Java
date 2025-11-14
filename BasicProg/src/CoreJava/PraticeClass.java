package CoreJava;

import java.util.TreeSet;

public class PraticeClass {

	public static void main(String[] args) {
		TreeSet t=new TreeSet(new MyComparatorNew());
		t.add("pasant");
		t.add("asant");
		t.add("wpasant");
		t.add("epwasant");
		t.add("qpasant");
		System.out.println(t);
		
		

	}

}
