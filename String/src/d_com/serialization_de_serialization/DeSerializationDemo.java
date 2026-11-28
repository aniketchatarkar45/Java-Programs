package d_com.serialization_de_serialization;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerializationDemo {

    public static void main(String[] args) {

        // File path from which Employee objects will be retrieved
        String filePath = "D:\\files\\Employee.txt";

        // try-with-resources automatically closes the streams
        try (FileInputStream fin = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fin)) {

            // Read Employee objects continuously until end of file
            while (true) {

                // Deserialize byte stream into Employee object
                Employee employee = (Employee) ois.readObject();

                // Display the retrieved Employee object
                System.out.println(employee);
            }

        } catch (EOFException e) {

            // EOFException occurs when there are no more objects to read
            System.out.println("End of file is reached.");

        } catch (IOException e) {

            // Handles file-related and input/output exceptions
            e.printStackTrace();

        } catch (ClassNotFoundException e) {

            // Handles exception if Employee class is not found
            e.printStackTrace();
        }
    }
}

