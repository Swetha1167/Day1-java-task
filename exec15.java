package day1;
class Student2
{
    int id;
    String name;
    Student2()
    {
        System.out.println("Default Constructor");
    }
    Student2(int a)
    {
        id = a;
        System.out.println("Student ID: " + id);
    }
    Student2(int a, String b)
    {
        id = a;
        name = b;

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }
}

public class exec15
{
    public static void main(String[] args)
    {
        Student2 s1 = new Student2();

        Student2 s2 = new Student2(101);

        Student2 s3 = new Student2(102, "Swetha");
    }
}