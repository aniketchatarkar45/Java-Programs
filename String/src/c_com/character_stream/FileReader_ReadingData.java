package c_com.character_stream;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileReader_ReadingData {

	public static void main(String[] args) throws FileNotFoundException 
	{
		String filePath = "C:\\new\\India.txt";
		
		FileReader fr = new FileReader(filePath);
		
		try(fr)
		{
			int data = 0;
			
			while(true) {
				data = fr.read();
				
				if(data == -1) {
					break;
				}
				IO.print((char) data);
			}
		}
		catch(Exception e) {
			IO.print(e);
		}
	}
}
