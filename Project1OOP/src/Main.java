import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main{
    public static void main(String[] args){
        Stopwatch stopwatch = new Stopwatch();
    }
}
class Stopwatch implements ActionListener{
    JFrame frame  = new JFrame();
    JButton start = new JButton("Start");
    JButton reset = new JButton("Reset");
    JButton exit = new JButton(("Exit"));
    JLabel display = new JLabel();
    int elapsedTime = 0;
    int seconds = 0;
    int minutes = 0;
    int hours  = 0;
    boolean started = false;
    String seconds_string = String.format("%02d",seconds);
    String minutes_string = String.format("%02d",minutes);
    String hours_string = String.format("%02d",hours);
    Timer timer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            elapsedTime += 1000;
            hours = elapsedTime / 3600000;
            minutes = (elapsedTime / 60000) % 60;
            seconds = (elapsedTime / 1000) % 60;
            String seconds_string = String.format("%02d",seconds);
            String minutes_string = String.format("%02d",minutes);
            String hours_string = String.format("%02d",hours);
            display.setText(hours_string + " : "  + minutes_string + " : " + seconds_string);
        }
    });
    Stopwatch(){frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520,420);
        frame.setLayout(null);
        display.setText(hours_string + " : "  + minutes_string + " : " + seconds_string);
        display.setBounds(100,100,300,100);
        display.setFont(new Font("Verdana",Font.PLAIN,35));
        display.setBorder(BorderFactory.createBevelBorder(1));
        display.setOpaque(true);
        display.setHorizontalAlignment(JTextField.CENTER);
        start.setBounds(100,200,100,50);
        start.setFont(new Font("Ink Free",Font.PLAIN,20));
        start.setFocusable(false);
        start.addActionListener(this);
        reset.setBounds(200,200,100,50);
        reset.setFont(new Font("Ink Free",Font.PLAIN,20));
        reset.setFocusable(false);
        reset.addActionListener(this);
        exit.setBounds(300,200,100,50);
        exit.setFont(new Font("Ink Free",Font.PLAIN,20));
        exit.setFocusable(false);
        exit.addActionListener(this);
        exit.setBackground(Color.red);
        frame.add(start);
        frame.add(reset);
        frame.add(exit);
        frame.add(display);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == exit){
            System.exit(0);
        }
        if(e.getSource() == start){
            if(!started){
                started = true;
                start.setText("Stop");
                start();
            }
            else{
                started = false;
                start.setText("Start");
                stop();
            }

        }
        if(e.getSource() == reset){
            started = false;
            start.setText("Start");
            reset();

        }


    }
    void start(){
        timer.start();
    }
    void stop(){
        timer.stop();
    }
    void reset(){
        timer.stop();
        elapsedTime = 0;
        seconds = 0;
        minutes = 0;
        hours = 0;
        String seconds_string = String.format("%02d",seconds);
        String minutes_string = String.format("%02d",minutes);
        String hours_string = String.format("%02d",hours);
        display.setText(hours_string + " : "  + minutes_string + " : " + seconds_string);


    }

}
