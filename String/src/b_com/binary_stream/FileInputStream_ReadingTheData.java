package b_com.binary_stream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileInputStream_ReadingTheData {

	public static void main(String[] args) throws FileNotFoundException 
	{
		String filePath = "C:\\new\\Hyderabad.txt";
		var fis = new FileInputStream(filePath);
		
		try(fis)
		{
			while(true)
			{
				int data = fis.read();

				if(data == -1) //EOF
				{
					break;
				}
				IO.print((char)data);
			}
		}
		catch(IOException e)
		{
			e.printStackTrace();			
		}
	}
}
