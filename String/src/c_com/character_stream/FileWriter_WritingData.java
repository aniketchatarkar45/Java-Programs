package c_com.character_stream;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriter_WritingData {

	public static void main(String[] args) throws IOException 
	{
		String filePath = "C:\\new\\India.txt";

		var fout = new FileWriter(filePath);

		try(fout)
		{
			String data = "India is a great country";

			fout.write(data);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		IO.println("Data stored");
	}
}
