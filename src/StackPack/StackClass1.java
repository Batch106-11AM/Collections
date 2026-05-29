package StackPack;

import java.util.Stack;

public class StackClass1 {

	public static void main(String[] args) {
		Stack T = new Stack();
		
		T.push(322);
		T.push("Ink Bottla");
		T.push(false);
		T.push(true);
		T.push("Parrot");
		
		
		System.out.println(T);
		
		T.pop();
		
		
		System.out.println(T);
		
	System.out.println(T.firstElement());	
	System.out.println(T.lastElement());
	System.out.println(T.peek());

	}

}
