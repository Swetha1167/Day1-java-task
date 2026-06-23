package day1;
import java.util.Scanner;

class BankAccount
{
    private int balance = 1000;

    void deposit(int amount)
    {
        balance = balance + amount;
    }

    void withdraw(int amount)
    {
        balance = balance - amount;
    }

    void checkBalance()
    {
        System.out.println("Balance: " + balance);
    }
}

public class exec17 {
	  public static void main(String[] args)
	    {
	        Scanner sc = new Scanner(System.in);

	        BankAccount b1 = new BankAccount();

	        System.out.println("Enter deposit amount:");
	        int d = sc.nextInt();
	        b1.deposit(d);

	        System.out.println("Enter withdraw amount:");
	        int w = sc.nextInt();
	        b1.withdraw(w);

	        b1.checkBalance();
	    }

}
