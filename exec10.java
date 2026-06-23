package day1;

public class exec10 {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println("Using Temp Variable");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int x = 30;
        int y = 40;

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("Without Temp Variable");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

    }

}