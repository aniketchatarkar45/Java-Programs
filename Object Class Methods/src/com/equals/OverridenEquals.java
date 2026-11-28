package com.equals;

class Student1 {
    int id;
    String name;

    Student1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        // Step 1 — check same reference
        if (this == obj) return true;

        // Step 2 — check null
        if (obj == null) return false;

        // Step 3 — check same class
        if (this.getClass() != obj.getClass()) return false;

        // Step 4 — cast and compare fields
        Student1 other = (Student1) obj;
        return this.id == other.id &&
               this.name.equals(other.name);
    }
}

public class OverridenEquals {
    public static void main(String[] args) {

        Student1 s1 = new Student1(1, "Alice");
        Student1 s2 = new Student1(1, "Alice");
        Student1 s3 = new Student1(2, "Bob");

        System.out.println(s1.equals(s2)); // true  ✅ same content
        System.out.println(s1.equals(s3)); // false ✅ different content
    }
}