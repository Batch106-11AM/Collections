package VectorPack;

import java.util.Vector;

public class VectorClass6 {

	public static void main(String[] args) {
		Vector R = new Vector(4 , 3);
		
		R.add("Elder");
		R.add("Younger");
		
	
		System.out.println("The Vector default capacity with 2 elements is : " +R.capacity());
		
		R.add("Father");
		R.add("Mother");
		R.add("My Nickname");
		
		System.out.println("The Vector default capacity with 5 elements is : " +R.capacity());
		
		R.add("Father");
		R.add("Mother");
		R.add("My Nickname");
		
		System.out.println("The Vector default capacity with 8 elements is : " +R.capacity());
		
		System.out.println(R.firstElement());
		System.out.println(R.lastElement());
		
	}

}
