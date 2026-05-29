package ArrayListPack;

import java.util.ArrayList;

public class ALClass12 {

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
	
	   H.clear();   
	  
	   
	   System.out.println(H);
	   
	 System.out.println(H.isEmpty());  
	 
	 H.add("Tiger");   
	 
	 System.out.println(H.isEmpty());  
		  
		  
	}

}
