package ArrayListPack;

import java.util.ArrayList;

public class ALClass6 {

	public static void main(String[] args) {
		ArrayList H = new ArrayList();
		
		H.add(6252);			//0
		H.add("Hello");         //1
		H.add(true);            //2
		H.add(false);           //3
		H.add("Run");           //4
		H.add(52352L);          //5
		H.add(true);            //6
		H.add("Tiger");         //7
		H.add(34623);           //8
		H.add(71223);           //9
		
	   System.out.println(H);
		
		ArrayList M = new ArrayList();
		
		M.add("Action");			
		M.add("Traffice");         
		M.add(32523);           
		M.add(true);  
		
		System.out.println(M);
		
		H.addAll(M);
		
		System.out.println(H);
	}

}
