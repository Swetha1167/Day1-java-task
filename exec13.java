package day1;
class Car
{
    String brand;
    String model;
    double price;

    void display()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();}}

public class exec13
{
    public static void main(String[] args)
    {
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.model = "Innova";
        c1.price = 2000000;

        Car c2 = new Car();
        c2.brand = "Hyundai";
        c2.model = "i20";
        c2.price = 900000;

        c1.display();
        c2.display();
    }
}

