package day1;
import java.util.Scanner;

public class exec9 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Basic salary:");
	    int basic=sc.nextInt();
	    
	    double HRA=basic*20;
	    double DA=basic*10;
	    double Tax=basic*0.5;
	    double total=basic+HRA+DA-Tax;
	    System.out.println("Basic Salary = " + basic);
        System.out.println("HRA = " + HRA);
        System.out.println("DA = " + DA);
        System.out.println("Tax = " + Tax);
        System.out.println("Net Salary = " + total);

    }

}