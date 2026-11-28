package com.hashCode;


class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        // combine all fields used in equals()
        int result = 31;
        result = 31 * result + id;
        result = 31 * result + (name == null ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (this.getClass() != obj.getClass()) return false;
        
        Student other = (Student) obj;  //down-casting
        return this.id == other.id &&
               this.name.equals(other.name);
    }
}

public class OverridenHashCode {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Alice");
        Student s2 = new Student(1, "Alice");

        System.out.println(s1.hashCode()); // 1968451 (same) ✅
        System.out.println(s2.hashCode()); // 1968451 (same) ✅
        System.out.println(s1.equals(s2)); // true ✅
    }
}