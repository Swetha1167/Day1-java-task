package day1;

class Student1
{
    int id;
    String name;

    Student1(int i, String n)
    {
        id = i;
        name = n;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class exec14
{
    public static void main(String[] args)
    {
        Student1 s1 = new Student1(101, "Swetha");

        s1.display();
    }
}