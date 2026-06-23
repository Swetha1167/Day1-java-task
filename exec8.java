package day1;
import java.util.Scanner;
public class exec8 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int sub1,sub2,sub3,sub4,sub5;
		int total;
		double average;
		double percentage;
		System.out.println("Enter the sub1 mark:");
		sub1=sc.nextInt();
		System.out.println("Enter the sub2 mark:");
		sub2=sc.nextInt();
		System.out.println("Enter the sub3 mark:");
		sub3=sc.nextInt();
		System.out.println("Enter the sub4 mark:");
		sub4=sc.nextInt();
		System.out.println("Enter the sub5 mark:");
		sub5=sc.nextInt();
		total=sub1+sub2+sub3+sub4+sub5;
		average=total/5;
		percentage=average;
		System.out.println("total:"+total);
		System.out.println("average:"+average);
		System.out.println("percentage:"+percentage);
	}

}
