import java.util.Scanner;

public class Task5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the three coefficients a,b,c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        QuadraticEquation eq1 = new QuadraticEquation(a,b,c);
        double disc = eq1.getDiscriminant();
        if(disc > 0){
            System.out.println("Root1: " + eq1.getRoot1() + "\nRoot2: " + eq1.getRoot2());
        }
        else if(disc == 0){
            System.out.println("Root: " + eq1.getRoot1());
        }
        else{
            System.out.println("This equation has imaginary roots!");
        }
    }
}
class QuadraticEquation{
    private double a;
    private double b;
    private double c;
    QuadraticEquation(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    double getA(){
        return a;
    }
    double getB(){
        return b;
    }
    double getC(){
        return c;
    }
    double getDiscriminant(){
        return b * b - 4 * a * c;
    }
    double getRoot1(){
        if(getDiscriminant() < 0 ){
            return 0;
        }
        return  (- b + getDiscriminant()) / 4 * a * c;
    }
    double getRoot2(){
        if(getDiscriminant() < 0 ){
            return 0;
        }
        return  (- b - getDiscriminant()) / 4 * a * c;
    }
}
