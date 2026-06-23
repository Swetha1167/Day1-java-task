package day1;

class Human
{
    void displayHuman()
    {
        System.out.println("This is Human class");
    }
}

class CollegeStudent extends Human
{
    void displayStudent()
    {
        System.out.println("Student Name: Swetha");
    }
}

class Staff extends Human
{
    void displayStaff()
    {
        System.out.println("Staff Name: Ravi");
    }
}

public class exec20
{
    public static void main(String[] args)
    {
        CollegeStudent s1 = new CollegeStudent();

        Staff t1 = new Staff();

        s1.displayHuman();
        s1.displayStudent();

        t1.displayHuman();
        t1.displayStaff();
    }
}