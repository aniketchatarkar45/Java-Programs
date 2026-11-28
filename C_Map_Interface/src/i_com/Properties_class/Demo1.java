package i_com.Properties_class;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Demo1 {

	public static void main(String[] args) throws IOException 
	{
		var fin = new FileInputStream("C:\\Users\\anike\\Downloads\\Properties\\db.properties");

		Properties prop = new Properties();
		prop.load(fin); //load properties file data in properties class

		String driver = prop.getProperty("driver");
		String user = prop.getProperty("userName");
		String pwd = prop.getProperty("password");

		IO.println("Driver class name is : "+driver);
		IO.println("Username is : "+user);
		IO.println("Password is : "+pwd);
	}
}
