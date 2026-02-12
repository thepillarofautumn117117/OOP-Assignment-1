public class Task4 {
    public static void main(String[] args) {
    Fan fan1 = new Fan();
    fan1.setSpeed(Fan.FAST);
    fan1.setRadius(10.0);
    fan1.setColor("yellow");
    fan1.setStatus(true);
    Fan fan2 = new Fan();
    fan2.setSpeed(Fan.MEDIUM);
    fan2.setRadius(5.0);
    fan2.setColor("blue");
    fan2.setStatus(false);
    System.out.println("Fan 1: "+fan1.tostring());
    System.out.println("Fan 2: "+fan2.tostring());
}
}
class Fan{
    static final int SLOW = 3;
    static final int MEDIUM = 2;
    static final int FAST = 1;
    private int speed;
    private boolean status;
    private double radius;
    String color;
    Fan(){
        speed = 3;
        status = false;
        radius = 5;
        color = "blue";
    }
    void setSpeed(int i){
        speed = i;
    }
    void setStatus(boolean b){
        status  = b;
    }
    void setRadius(double r){
        radius = r;
    }
    void setColor(String s){
        color = s;
    }
    int getSpeed(){
        return speed;
    }
    boolean getStatus(){
        return status;
    }
    double getRadius(){
        return radius;
    }
    String getColor(){
        return color;
    }
    String tostring() {
        if (status) {
            return "Fan speed: " + speed + ", Color: " + color + ", Radius: " + radius;
        } else {
            return "Color: " + color + ", Radius: " + radius + " (fan is off)";
        }
    }



}