package e_com.methods_of_string_class;

/*
It is a used to encode the string into bytes. It converts the string into a sequence Of bytes (Binary Data) and
returns an array Of bytes.
It is useful to write the binary data into binary streams file.
 */

public class O_getBytes_method {

	public static void main(String[] args)
	{
		String sl ="abcdefgh";
		
		byte[] bytes = sl.getBytes();
		
		for(byte b : bytes)
		{
			IO.println(b);
		}


	}

}
