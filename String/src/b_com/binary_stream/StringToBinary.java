package b_com.binary_stream;

public class StringToBinary {

	public static void main(String[] args) 
	{
		String str = "ABCDEF";

		byte[] binaryData = str.getBytes();

		for(byte data : binaryData)
		{
			System.out.println(data); //65 66 67 68 69 70
		}
	}

}
