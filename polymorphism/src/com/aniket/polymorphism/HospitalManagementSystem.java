package com.aniket.polymorphism;

import java.util.*;

public class HospitalManagementSystem
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        
        int choice = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        sc.nextLine();
        int age = sc.nextInt();
        String role = sc.nextLine();

        switch(choice)
        {
            case 1 ->
            {
                String specialization = sc.nextLine();

                Doctor staff = new Doctor(name, age, role, specialization);
                staff.Work();
            }
            case 2 ->
            {
                int expt = sc.nextInt();
                sc.nextLine();

                Nurse staff = new Nurse(name, age, role, expt);
                staff.Work();
            }

            case 3 ->
            {
                HospitalStaff staff = new HospitalStaff(name, age, role);
                staff.Work();
            }

            default -> IO.println("Invalid choice!");
        }
    }
}

class HospitalStaff
{
    private String name;
    private int age;
    private String role;
    
    public HospitalStaff(String name, int age, String role)
    {
        this.name = name;
        this.age = age;
        this.role = role;
    }

    public void Work()
    {
        System.out.println(role+" "+name+" is working massage");
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }
}

class Doctor extends HospitalStaff
{
    private String specialization;

    public Doctor(String name, int age, String role, String specialization)
    {   
        super(name, age, role);
        this.specialization = specialization;
    }

    @Override
    public void Work()
    {
        System.out.println(getRole()+" "+getName()+" with specialization in "+specialization+" is treating patients.");
    }
}

class Nurse extends HospitalStaff
{
    private int yearsOfExperience;

    public Nurse(String name, int age, String role, int yearsOfExperience)
    {   
        super(name, age, role);
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public void Work()
    {
        System.out.println(getRole()+" "+getName()+" with "+yearsOfExperience+" years of experience is taking care of patients.");
    }
}
