package VectorPack;

import java.util.Vector;

public class VectorClass3 {

	public static void main(String[] args) {
		Vector R = new Vector();
		
		R.add(6252);
		R.add("Hello");
		R.add(true);
		R.add(false);
		R.add("Run");
		R.add(52352L);
		R.add(true);
		R.add("Tiger");
		R.add(34623);
	
		System.out.println("The Vector default capacity with 9 elements is : " +R.capacity());
		
		R.add("Hello");
		
		System.out.println("The Vector default capacity with 10 elements is : " +R.capacity());
		
		R.add("Train");
		
		System.out.println("The Vector capacity with 10+ elements is : " +R.capacity());
		
		
		R.add(6252);
		R.add("Hello");
		R.add(true);
		R.add(false);
		R.add("Run");
		R.add(52352L);
		R.add(true);
		R.add("Tiger");
		R.add(34623);
		R.add("Hello");
		
		System.out.println("The Vector capacity with 20+ elements is : " +R.capacity());
		
	}

}
