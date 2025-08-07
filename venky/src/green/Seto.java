package green;

import java.util.HashSet;
import java.util.TreeSet;
public class Seto {

	public void runh() {
		HashSet<Integer> h=new HashSet<Integer>();
		h.add(5);
		h.add(8);
		h.add(67);
		h.add(45);
		System.out.println("hashset");
		System.out.println(h);
		System.out.println(h.contains(7));
		System.out.println(h.size());
	    h.add(9);
	    System.out.println(h.size());

	}
	public void funt() {
		TreeSet<Integer> h=new TreeSet<Integer>();
		h.add(5);
		h.add(8);
		h.add(67);
		h.add(45);
		System.out.println("treeset");
		System.out.println(h);
		System.out.println(h.contains(7));
		System.out.println(h.size());
	    h.add(9);
	    System.out.println(h.size());
	    int x=h.pollFirst();
	    
	    System.out.println(x);
	    
	}

	
	}


