package com.clone;

class Product implements Cloneable
{
    private Integer id;
    private String name;

    public Product(Integer id, String name)
    {
        super();
        this.id = id;
        this.name = name;
    }

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    @Override
    public String toString()
    {
        return "Product [id=" + id + ", name=" + name + "]";
    }

    // Overriding clone() from Object class
    @Override
    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}

public class CloneMethodDemo1
{
    public static void main(String[] args) throws CloneNotSupportedException
    {
        Product p1 = new Product(111, "Laptop");

        IO.println(p1);

        Product p2 = (Product) p1.clone();

        IO.println(p2);

        IO.println("Modify the original Object");

        p1.setId(222);
        p1.setName("HP ENVY");

        IO.println(p1 + " : " + p2);
    }
}