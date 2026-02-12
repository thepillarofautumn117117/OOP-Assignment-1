public class Task6 {
    public static void main(String[] args){
        Employee e1 = new Employee("Awais","Khalil",5000);
        Employee e2 = new Employee("Waleed", "Ahmed",10000);
        System.out.println("The salary of " +e1.firstName + " " + e1.lastName + " is: " + e1.getMonthlySalary());
        System.out.println("The salary of " +e2.firstName + " " + e2.lastName + " is: " + e2.getMonthlySalary());
        e1.setMonthlySalary(110/100.0 * (e1.getMonthlySalary()));
        e2.setMonthlySalary(110/100.0 * (e2.getMonthlySalary()));
        System.out.println("\nThe updated salaries are: ");
        System.out.println("The salary of " +e1.firstName + " " + e1.lastName + " is: " + e1.getMonthlySalary());
        System.out.println("The salary of " +e2.firstName + " " + e2.lastName + " is: " + e2.getMonthlySalary());
    }

}
class Employee{
    String firstName;
    String lastName;
    double monthlySalary;
    Employee(String first_name, String last_name, double monthly_salary ){
        firstName = first_name;
        lastName = last_name;
        monthlySalary = monthly_salary;
    }
    void setFirstName(String n){
        firstName = n;
    }
    void setLastName(String n){
        lastName = n;
    }
    void setMonthlySalary(double n){
        if(n < 0) {
            System.out.println("Invalid input! Salary cannot be negative.");
           return;
        }
        monthlySalary = n;
    }
    String getFirstName(){
        return firstName;
    }
    String getLastName(){
        return lastName;
    }
    double getMonthlySalary(){
        return monthlySalary;
    }

}
