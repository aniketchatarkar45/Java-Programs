package g_com.WildCard;

class Box<T> // Generic class: T represents a type parameter.
{
    private T data; // Stores data of the specified type.

    public Box(T data) // Constructor accepts data of type T.
    {
        this.data = data;
    }

    public T getData() // Returns data of type T.
    {
        return this.data;
    }
}

record Employee(Integer id, String name) {
	
}

public class TypeParameter
{
    public static void main(String[] args)
    {
        // T is replaced with Integer.
        Box<Integer> intType = new Box<>(12);
        System.out.println("Int type: " + intType.getData());

        // T is replaced with Character.
        Box<Character> charType = new Box<>('A');
        System.out.println("Char type: " + charType.getData());

        // T is replaced with Employee.
        Box<Employee> empType = new Box<>(new Employee(1, "Scott"));
        System.out.println("Employee type: " + empType.getData());
    }
}