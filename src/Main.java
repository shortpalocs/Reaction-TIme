import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    static boolean idle = true;
    static boolean waiting;
    static double startTIme;

    public static void main(String args[]) {
        JFrame frame = new JFrame();
        frame.setSize(800, 600);
        frame.setTitle("Reaction Time!");

        JButton button = new JButton("Click me to start the game!");
        button.setPreferredSize(new Dimension(2, 2));
        frame.add(button);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (idle) {
                    idle = false;
                    waiting = true;

                    button.setText("Get ready..");
                    button.setBackground(Color.RED);

                    int rand = (int) ((Math.random() * 4 + 1) * 1000);
                    Timer timer = new Timer(rand, f -> {
                        button.setText("CLICK!!!");
                        button.setBackground(Color.GREEN);
                        startTIme = System.currentTimeMillis();
                    });
                    timer.setRepeats(false);
                    timer.start();

                } else if (button.getBackground() == Color.GREEN) {
                    double reactionTime = System.currentTimeMillis() - startTIme;
                    button.setText("Your reaction time is: " + reactionTime + " milliseconds.");
                    button.setBackground(Color.gray);
                    idle = true;
                    waiting = false;
                }
            }
        });
        frame.setVisible(true);
    }
}