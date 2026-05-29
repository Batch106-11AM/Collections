package ArraysPack;

public class Array5 {

	public static void main(String[] args) {
		int[] marks = new int[12];
		
			
		marks[3] = -45;
		marks[0] = 71;
		marks[7] = 93;
		marks[4] = 87;
		marks[1] = 37;
		//marks[12] = 99;  // java.lang.ArrayIndexOutOfBoundsException: 
		
		System.out.println("The Number of Elemets can be stored in array is " +marks.length);
		
		for(int y = 0 ; y < marks.length ; y++)
		{
			System.out.println(marks[y]);
		}
		
		
	}

}
