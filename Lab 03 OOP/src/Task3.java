import java.util.Random;
public class Task3 {
    public static void main(String[] args){
        StopWatch watch  = new StopWatch();
        int size = 100000;
        double[] numbers = new double[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextDouble() * 100000;
        }
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        selectionSort(numbers);
        watch.stop();
        System.out.println("The elapsed time is: " + watch.getElapsedTime() + " milliseconds.");
    }
    static void selectionSort(double[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            double currentMin = list[i];
            int currentMinIndex = i;
            for (int j = i + 1; j < list.length; j++) {
                if (currentMin > list[j]) {
                    currentMin = list[j];
                    currentMinIndex = j;
                }
            }
            if (currentMinIndex != i) {
                list[currentMinIndex] = list[i];
                list[i] = currentMin;
            }
        }
    }
}
class StopWatch{
    private long startTime;
    private long endTime;
    StopWatch(){
        this.startTime = System.currentTimeMillis();
    }
    long getStartTime(){
        return startTime;
    }
    long getEndTime(){
        return  endTime;
    }
    void start(){
        startTime = System.currentTimeMillis();
    }
    void stop(){
        endTime = System.currentTimeMillis();
    }
    long getElapsedTime(){
        return endTime - startTime;
    }
}
