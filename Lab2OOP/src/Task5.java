public class Task5 {
    public static void main(String[] args){
        Date entry1 = new Date(30,1,2026);
        entry1.displayDate();
    }
}
class Date{
    int day;
    int month;
    int year;
    Date(int d, int m, int y){
        day = d;
        month = m;
        year = y;
    }
    void setDay(int d1){
        day = d1;
    }
    void setMonth(int m1){
        month = m1;
    }
    void setYear(int y1){
        year = y1;
    }
    int getDay(){
        return day;
    }
    int getMonth(){
        return month;
    }
    int getYear(){
        return year;
    }
    void displayDate(){
        System.out.println("Day/Month/Year: " + day + "/" + month + "/" + year);
    }
}
