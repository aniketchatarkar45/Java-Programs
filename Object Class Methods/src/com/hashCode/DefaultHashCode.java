package com.hashCode;

// Plain class — NO override
class Employee {
    Integer id;
    String name;

    Employee(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
    // hashCode() and equals() NOT overridden
}

public class DefaultHashCode {
    public static void main(String[] args) {

        Employee s1 = new Employee(1, "Alice");
        Employee s2 = new Employee(1, "Alice");

        System.out.println(s1.hashCode()); // 123456 ❌ different
        System.out.println(s2.hashCode()); // 789012 ❌ different
        System.out.println(s1.equals(s2)); // false  ❌ different
    }
}

//Default hashCode() gives different values for same content — wrong!