import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.model = "Corolla";
        c1.year = 2015;
        c1.mileage = 10000;
        Car c2 = new Car();
        c2.brand = "Honda";
        c2.model = "Civic";
        c2.year = 2012;
        c2.mileage = 20000;
        Car c3 = new Car();
        c3.brand = "Suzuki";
        c3.model = "Bolan";
        c3.year = 2000;
        c3.mileage = 50000;
        c3.showCarDetails();
        c2.showCarDetails();
        System.out.println("Age of " + c2.model + " is: " + c2.calculateCarAge());
        System.out.println(c3.model + " is a vintage car: " + c3.isVintageCar());
        Scanner input = new Scanner(System.in);
        System.out.print("Enter amount to update mileage of " + c1.brand +c1.model + " :" );
        double amount = input.nextDouble();
        c1.updateMileage(amount);
        c1.showCarDetails();

    }
}
class Car{
    String brand;
    String model;
    int year;
    double mileage;
    void showCarDetails(){
        System.out.println("\nBrand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Mileage: " + mileage);
    }
    int calculateCarAge(){
        return (2026 - year);
    }
    boolean isVintageCar(){
        return (2026 - year) > 25;
    }
    void updateMileage(double newMileage){
        if(newMileage > mileage)
        {
            mileage = newMileage;
        }
        else{
            System.out.println("Invalid Data! Mileage remains unchanged.");
        }
    }
}
