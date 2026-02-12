import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Patient Health Data:");
        System.out.print("First Name: ");
        String firstName = input.nextLine();
        System.out.print("Last Name: ");
        String lastName = input.nextLine();
        System.out.print("Gender: ");
        char gender = input.nextLine().charAt(0);
        System.out.print("Birth Month (1-12): ");
        int m = input.nextInt();
        System.out.print("Birth Day: ");
        int d = input.nextInt();
        System.out.print("Birth Year: ");
        int y = input.nextInt();
        System.out.print("Height in inches: ");
        double h = input.nextDouble();
        System.out.print("Weight in pounds: ");
        double w = input.nextDouble();
        HealthProfile patient1 = new  HealthProfile(firstName,lastName,gender,d, m ,y ,h, w);
        System.out.println("\nHEALTH REPORT: ");
        System.out.print("\nPatient:    " + "\nFirst Name: " +  patient1.getFirstName() +  "\nLast Name: " + patient1.getLastName() + "\nGender: "  + patient1.getGender());
        System.out.print("\nDOB: " + d + "/" + m  + "/" + y +  "\nAge: " + patient1.calculateAge() );
        System.out.print("\nHeight:  " + patient1.getHeight() +   "\nWeight: " + patient1.getWeight() );
        System.out.print("\nBMI: " +  patient1.calculateBMI());
        System.out.print("\nMax Heart Rate: " + patient1.calculateMaxHeartRate());
        System.out.print("\nTarget Heart Rate Range: " +  patient1.calculateTargetHeartRateRange());

        System.out.println("\nBMI VALUES REFERENCE");
        System.out.println("Underweight: less than 18.5");
        System.out.println("Normal:      between 18.5 and 24.9");
        System.out.println("Overweight:  between 25 and 29.9");
        System.out.println("Obese:       30 or greater");
    }
}
class HealthProfile{
    private String firstName;
    private String lastName;
    private char gender;
    private double height;
    private double weight;
    private int monthOfBirth;
    private int yearOfBirth;
    private int dayOfBirth;
    HealthProfile(String firstName,String lastName,char gender, int dayOfBirth, int monthOfBirth, int yearOfBirth, double height, double weight){
        this.firstName = firstName;
        this.lastName =lastName;
        this.gender = gender;
        this.dayOfBirth = dayOfBirth;
        this.monthOfBirth = monthOfBirth;
        this.yearOfBirth = yearOfBirth;
        this.height = height;
        this.weight = weight;
    }
    void setFirstName(String s){
        firstName = s;
    }
    void setLastName(String s){
        lastName = s;
    }
    void setGender(char ch){
        gender = ch;
    }
    void setDayOfBirth(int d){
        dayOfBirth = d;
    }
    void setMonthOfBirth(int m){
        monthOfBirth = m;
    }
    void setYearOfBirth(int m){
        yearOfBirth = m;
    }
    void setHeight(double h){
        height = h;
    }
    void setWeight(double w){
        weight = w;
    }
    String getFirstName(){
        return  firstName;
    }
    String getLastName(){
        return lastName;
    }
    char getGender(){
        return gender;
    }
    int getDayOfBirth(){
        return dayOfBirth;
    }
    int getMonthOfBirth(){
        return  monthOfBirth;
    }
    int getYearOfBirth(){
        return  yearOfBirth;
    }
    double getHeight(){
        return  height;
    }
    double getWeight(){
        return weight;
    }
    double calculateBMI(){
        return  (weight * 703) / (height * height);
    }
    int calculateAge(){
        return 2026 - yearOfBirth;
    }
    int calculateMaxHeartRate(){
        return 220 - calculateAge();
    }
    String calculateTargetHeartRateRange(){
        int r1 = (int)(calculateMaxHeartRate() * 0.50);
        int r2 = (int)(calculateMaxHeartRate() * 0.85);

        return  "[" + r1 + ", " + r2 + "]";
    }



}