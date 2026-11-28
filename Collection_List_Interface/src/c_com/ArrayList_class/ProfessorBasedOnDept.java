package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.List;

// Get professors list based on the department

record Professor(String name, String specialization)
{
}

class Department
{
    private String name;
    private List<Professor> listOfProfessors;

    public Department(String name)
    {
        this.name = name;
        listOfProfessors = new ArrayList<>();
    }

    public String getName()
    {
        return this.name;
    }

    public void addProfessor(Professor professor)
    {
        listOfProfessors.add(professor);
    }

    public List<Professor> getListOfProfessors()
    {
        return listOfProfessors;
    }
}

public class ProfessorBasedOnDept
{
    public static void main(String[] args)
    {
        Department cs = new Department("Computer Science");

        cs.addProfessor(
            new Professor("Dr James", "Java")
        );

        cs.addProfessor(
            new Professor("Dr Scott", "Data Science")
        );

        cs.addProfessor(
            new Professor("Dr Alen", "AI")
        );

        IO.println(
            "Professors in " + cs.getName() + " department"
        );

        cs.getListOfProfessors().forEach(IO::println);
    }
}