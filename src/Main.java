    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.util.Random;

    public class Main {

        static boolean idle = true;
        static boolean waiting; // Screen says wait, delay randomly
        boolean ready; // Turn screen green, start timing
        boolean clicked = false; // measure time
        static double startTIme; // measure from when click state is activated

        public static void main(String args[]) {
            JFrame frame = new JFrame();
            frame.setSize(800, 600);
            frame.setTitle("67 mango");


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


                         int rand = (int) ((Math.random() * 4 + 1) * 1000); // Once timer is finished after X seconds, run code below
                         Timer timer = new Timer(rand, f -> {


                             button.setText("CLICK!!!");
                             button.setBackground(Color.GREEN);
                             startTIme = System.currentTimeMillis();
                         });
                         timer.setRepeats(false);
                         timer.start();

                         }
                         else if (button.getBackground() == Color.GREEN) {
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

