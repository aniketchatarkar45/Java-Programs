package com.equals;


//Example — default equals()
class Student {
 int id;
 String name;

 Student(int id, String name) {
     this.id = id;
     this.name = name;
 }
}

public class DefaultEquals {
 public static void main(String[] args) {

     Student s1 = new Student(1, "Alice");
     Student s2 = new Student(1, "Alice");

     System.out.println(s1 == s2);           // false ❌ different objects
     System.out.println(s1.equals(s2));      // false ❌ default checks reference
 }
}

//Default equals() only checks memory address — not actual content!