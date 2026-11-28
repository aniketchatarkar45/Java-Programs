package b_com.Stack_class;

import java.util.Stack;

public class ReverseTheStringUsing_empty_method {

	public static void main(String[] args) 
	{
		String str = "JavaTech";
		
		Stack<Character> stk = new Stack<Character>();
		
		//1 approach
		for(char ch : str.toCharArray())
		{
			stk.push(ch);
		}
			
		while(!stk.empty())
		{
			IO.println(stk.pop());
		}
		
		//2 approach
//		for(int i=str.length()-1; i>=0; i--)
//		{
//			stk.push(str.charAt(i));
//		}
		
		
	}
}
