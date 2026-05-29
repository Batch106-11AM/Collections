package TreeSetPack;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class TestSetClass2 {

	public static void main(String[] args) {
		TreeSet H = new TreeSet();
		
		H.add("mango");
		H.add("Hello");
		H.add("java");
		H.add("Apple");
		H.add("Run");
		H.add("pratice");
		H.add("Selenium");
		H.add(5434);   //class java.lang.String cannot be cast to class java.lang.Integer
		H.add("Tiger");
		H.add("Angry");
		H.add("kite");
		
		System.out.println(H);

	}

}
