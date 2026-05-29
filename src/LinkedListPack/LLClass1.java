package LinkedListPack;

import java.util.ArrayList;
import java.util.LinkedList;

public class LLClass1 {

	public static void main(String[] args) {
		LinkedList H = new LinkedList();
		
		H.add(6252);
		H.add("Hello");
		H.add(true);
		H.add(false);
		H.add("Run");
		H.add(52352L);
		H.add(true);
		H.add("Tiger");
		H.add(34623);
		H.add(71223);
		
	    System.out.println(H);
	    
	    H.addFirst("Black");
	    H.addLast("White");
	    
	    System.out.println(H);
	    
	    H.removeFirst();
	    H.removeLast();
	    
	    
	    System.out.println(H);
	    
	    
	    
	    
		
		
		

	}

}
