package day1;

import java.util.Scanner;

class Stud{
    private int id;
    private String name;
    
    public void  setId(int id)
    {
       this.id=id;
    }

   public void setName(String name)
    {
        this.name = name;
    }
    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }
}

public class exec18 {
	public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Stud s1 = new Stud();

        System.out.println("Enter ID:");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        s1.setId(id);
        s1.setName(name);

        System.out.println("ID: " + s1.getId());
        System.out.println("Name: " + s1.getName());
    }

}
