package day1;

	class Student
	{
	    int studentId;
	    String studentName;
	    String department;
	}

	public class exec11
	{
	    public static void main(String[] args)
	    {
	        Student s1 = new Student();

	        s1.studentId = 101;
	        s1.studentName = "Swetha";
	        s1.department = "CSE";

	        System.out.println("Student ID: " + s1.studentId);
	        System.out.println("Student Name: " + s1.studentName);
	        System.out.println("Department: " + s1.department);
	    }
	}


