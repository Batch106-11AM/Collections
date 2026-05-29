package TreeSetPack;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class TestSetClass5 {

	public static void main(String[] args) {
		TreeSet H = new TreeSet();
		
		H.add(457357);
		H.add(23533);
		H.add(442);
		H.add(145);
		H.add(521);
		H.add(44625);
		H.add(8742);
		H.add(2266);   
		H.add(6321);
		H.add(372);
		H.add(94244);
		
		System.out.println(H);
		
		Iterator E = H.descendingIterator();
		
		//System.out.println(E);
		
		while(E.hasNext())
		{
			System.out.println(E.next());
		}
		
		

	}

}
