package com.toString;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + "]";
    }
}

public class ToStringDemo1 {
    public static void main(String[] args) {
        Student s = new Student(101, "Aniket");

        System.out.println(s);
        System.out.println(s.toString());
    }
}