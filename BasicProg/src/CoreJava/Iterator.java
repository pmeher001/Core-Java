package CoreJava;

import java.util.ArrayList;
import java.util.*;

public class Iterator 
{
	public static void main(String[] args) 
	{
		
	ArrayList<Integer> a1=new ArrayList<Integer>();
	a1.add(1);
	a1.add(12);
	a1.add(13);
	a1.add(11);
	a1.add(8);
	System.out.println(a1);
	
    java.util.Iterator itr = a1.iterator();
	while(itr.hasNext())
	{
		Integer next = (Integer)itr.next();
		System.out.println(next);
	}
	
	
		
		
	}

}
