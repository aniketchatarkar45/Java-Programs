package com.finalize;

class Product
{
    private Integer id;
    private String name;

    public Product(Integer id, String name)
    {
        super();
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString()
    {
        return "Product [id=" + id + ", name=" + name + "]";
    }

    // Overriding finalize() from Object class
    @Override
    protected void finalize() throws Throwable
    {
        IO.println("Finalize method called for: " + name);

        super.finalize();
    }
}

public class FinalizeDemo
{
    public static void main(String[] args) throws Exception
    {
        Product p1 = new Product(111, "Laptop");

        IO.println(p1);

        // Making the object unreachable
        p1 = null;

        // Requesting JVM for Garbage Collection
        System.gc();

        // Give JVM some time
        Thread.sleep(1000);

        IO.println("Main method completed");
    }
}
