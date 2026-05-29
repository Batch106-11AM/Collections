package ArraysPack;

public class MultiArray1 {

	public static void main(String[] args) {
		String[][] marks = new String[2][5];
		
			
		marks[1][2] = "OneTwo";
		marks[0][2] = "ZeroTwo";
		marks[1][4] = "OneFour";
		marks[0][4] = "ZeroFour";
		marks[1][0] = "OneZero";
		marks[0][0] = "ZeroZero";
		marks[1][3] = "OneThree";
		marks[0][3] = "ZeroThree";
		marks[1][1] = "OneOne";
		marks[0][1] = "ZeroOne";
		
		
		System.out.println("Rows -->  " +marks.length);
		
	for(int k = 0 ; k < marks.length ; k++)
	{
		for(int r = 0 ; r <= 4 ; r++)
		{
			System.out.print(marks[k][r] +"  ");
		}
		System.out.println();
	}
		
	}

}
