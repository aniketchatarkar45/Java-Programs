package com.getClass;

class Student {
	
}

public class GetClassDemo {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println(s.getClass());  //fully qualified name : package + class
        System.out.println(s.getClass().getSimpleName());  //class Name
    }
}