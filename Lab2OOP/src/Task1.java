public class Task1 {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.studentName = "Awais";
        s1.studentId = "RWAICSPM2219707";
        s1.marks = 100;
        Student s2 = new Student();
        s2.studentName = "Waleed";
        s2.studentId = "RWAICSPM2219702";
        s2.marks = 80.2;
        s1.displayStudentDetails();
        s2.displayStudentDetails();
    }
}
class Student{
    String studentName;
    double marks;
    String studentId;
    void displayStudentDetails(){
        System.out.print("Student ID: " + studentId + "\nStudent Name: " + studentName + "\nMarks: " + marks + "\n" );
    }
}