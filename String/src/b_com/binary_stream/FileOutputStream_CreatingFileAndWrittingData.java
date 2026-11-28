package b_com.binary_stream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStream_CreatingFileAndWrittingData {

	public static void main(String[] args) throws FileNotFoundException 
	{
		String filePath = "C:\\new\\Hyderabad.txt";

		var fout = new FileOutputStream(filePath);

		try(fout)
		{
			String data = "Hyderabad is a nice city, An IT City";
			byte[] binaryData = data.getBytes();

			fout.write(binaryData);
		}
		catch(IOException e)
		{
			System.err.println("IO exception encounter");
		}
		IO.println("Data stored");
	}
}
