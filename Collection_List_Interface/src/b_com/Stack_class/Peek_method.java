package b_com.Stack_class;

import java.util.Stack;

public class Peek_method {

	public static void main(String[] args) 
	{
		Stack<String> stk = new Stack<>();
		
		stk.push("Mango");
		stk.push("Banana");
		stk.push("Orange");
		stk.push("Watermalon");
		stk.push("PineApple");
		
//		IO.println(stk.peek());
		String fruit = stk.peek();              //peek() will only return the element. [not delete]
		IO.println("Element at Top : "+fruit);
		IO.println("Stack element are : "+stk);
	}
}
