import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Map1 
{
	public static void main(String[] args) {
		HashMap h=new HashMap();
		h.put(1,"Prasant");
		h.put(2,"Ankit");
		h.put(8,"Himesh");
		h.put(5,"Subham");
		System.out.println(h);
		
		
		Set e = h.entrySet();
		Iterator itr = e.iterator();
		while(itr.hasNext())
		{
			Map.Entry m1=(Map.Entry)itr.next();
			System.out.println(m1.getKey()+""+m1.getValue());
		}
		
		
		ArrayList a1=new ArrayList();
		a1.add(1);
		a1.add(2);
		a1.add(43);
		a1.add(21);
		a1.add(90);
		System.out.println(a1);
		
		Iterator itr1 = a1.iterator();
		while(itr1.hasNext())
		{
			System.out.println(itr1.next());
		}
		
		
		
		
		
		
		
	}

}
