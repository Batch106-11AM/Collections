package ArrayListPack;

import java.util.ArrayList;

public class ALClass18 {

	public static void main(String[] args) {
		ArrayList H = new ArrayList();
		
		H.add(6252);			
		H.add("Hello");         
		H.add(true);            
		H.add(false);           
		H.add("Run");           
		H.add(52352L);          
		H.add(true);            
		H.add("Tiger"); 
		H.add("Run");           
		H.add(52352L);          
		H.add(true); 
		H.add(34623);           
		H.add(71223);    
		H.add("Hello");         
		H.add(true);            
		H.add(false);           
		H.add("Run"); 
		
	   System.out.println(H);
	   
	   H.add(0, "Yellow");
	   
	   System.out.println(H);
	   
	   
	   H.add(H.size(), "Red");
	   
	   System.out.println(H);
	   
	      
		  
	}

}
