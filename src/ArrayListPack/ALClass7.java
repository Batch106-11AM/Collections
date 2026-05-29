package ArrayListPack;

import java.util.ArrayList;

public class ALClass7 {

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
		
	ArrayList K = new ArrayList();
		
		K.add(6252);			//0
		K.add("Hello");         //1
		K.add(true);            //2
		K.add(false);           //3
		K.add("Run");           //4
		K.add(52352L);          //5
		K.add("true");            //6
		K.add("Tiger");         //7
		K.add(34623);           //8
		K.add(71223);           //9
		
		  System.out.println(K);
		  
	System.out.println(H.equals(K));	  
		  
		  
	}

}
