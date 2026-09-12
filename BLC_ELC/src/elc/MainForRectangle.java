package elc;

import blc.Rectangle;

public class MainForRectangle {
	public static void main()
	{
		int length = Integer.parseInt(IO.readln("Enter length : "));
		int width = Integer.parseInt(IO.readln("Enter width : "));
		
		Rectangle.findArea(length, width);
	}
}
