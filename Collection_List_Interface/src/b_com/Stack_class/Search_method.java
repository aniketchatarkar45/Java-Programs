package b_com.Stack_class;

import java.util.Stack;

public class Search_method {

	public static void main(String[] args) 
	{
		Stack<String> stk = new Stack<>();
		
		stk.push("Mango");
		stk.push("Banana");
		stk.push("Orange");
		
		IO.println("Offset position is : "+stk.search("Mango")); //3
		IO.println("Offset position is : "+stk.search("Grapes")); //-1   [if element is not present then it will return -1]
		IO.println("Is stack Empty? : "+stk.empty()); //false
		IO.println("Index position is : "+stk.indexOf("Mango")); //0
	}
}