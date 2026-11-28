package b_com.Stack_class;

import java.util.Stack;

public class Push_and_pop {

	public static void main(String[] args) 
	{
		Stack<Integer> stk = new Stack<Integer>();
		
		try
		{
			stk.push(10);
			stk.push(34);
			stk.push(14);
			stk.push(9);
			stk.push(220);
			
			IO.println("After insertion elements are : "+stk.toString());
			
			IO.println(stk.pop());  //220   //pop() will return and delete the element
			IO.println(stk.pop());  //9
			IO.println(stk.pop());  //14
			IO.println(stk.pop());  //34
			IO.println(stk.pop());  //10
//			IO.println(stk.pop());  //java.util.EmptyStackException
			
			IO.println("After deletion elements are : "+stk.toString()); //[]
			IO.println("Is the stack empty? :"+stk.empty()); //true
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
