package ArraysPack;

public class Array7 {

	public static void main(String[] args) {
		Object[] marks = new Object[12];
		
			
		marks[3] = "sugar";
		marks[0] = "eagle";
		marks[7] = "sleep";
		marks[4] = "teach";
		marks[1] = "train";
		marks[11] = true;
		marks[2] = 3532;
		marks[5] = 45L;
				
		System.out.println("The Number of Elemets can be stored in array is " +marks.length);
		
		for(int y = 0 ; y < marks.length ; y++)
		{
			System.out.println(marks[y]);
		}
		
		
	}

}
