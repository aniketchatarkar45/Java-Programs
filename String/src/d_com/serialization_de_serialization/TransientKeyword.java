package d_com.serialization_de_serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Serializable interface allows Customer objects to be serialized
class Customer implements Serializable {

    // Maintains version compatibility during serialization/deserialization
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;

    // transient variables are not serialized; default value after deserialization is null
    private transient String address;   //default values => null
  
    // transient variables are not serialized; default value after deserialization is 0.0
    private transient double balance;   //default values => 0.0

    private long mobileNumber;

    public Customer(int id, String name, String address,
                    double balance, long mobileNumber) {
        super();
        this.id = id;
        this.name = name;
        this.address = address;
        this.balance = balance;
        this.mobileNumber = mobileNumber;
    }

    // Displays Customer object data
    @Override
    public String toString() {
        return "Customer [id=" + id
                + ", name=" + name
                + ", address=" + address
                + ", balance=" + balance
                + ", mobileNumber=" + mobileNumber + "]";
    }
}


// Main class for Serialization and Deserialization
public class TransientKeyword {

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        // Creating Customer object
        Customer customer = new Customer(101, "Scott", "Ameerpet", 120000, 9812345678L);

        // ---------------- SERIALIZATION ----------------

        // FileOutputStream writes data into the file
        // ObjectOutputStream converts the object into a byte stream
        var fout = new FileOutputStream("D:\\files\\Customer.txt");
        var oos = new ObjectOutputStream(fout);

        try (fout; oos) {

            // Serialize Customer object into the file
            oos.writeObject(customer);

            System.out.println("Customer Object stored ...");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // ---------------- DESERIALIZATION ----------------

        // FileInputStream reads data from the file
        // ObjectInputStream converts byte stream back into an object
        var fin = new FileInputStream("D:\\files\\Customer.txt");
        var ois = new ObjectInputStream(fin);

        try (fin; ois) {

            // Deserialize the Customer object
            Customer customer1 = (Customer) ois.readObject();

            // Display deserialized object
            System.out.println(customer1);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
