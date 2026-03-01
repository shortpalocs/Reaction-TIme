import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    static boolean idle = true; // Game is in idle position, "Click me to start the game!"
    static boolean waiting; // On Get Ready screen
    static double startTIme; // Track time since button needs to be clicked

    public static void main(String args[]) {
        JFrame frame = new JFrame(); // Make new window
        frame.setSize(800, 600); // Set window resolution
        frame.setTitle("Reaction Time!"); // WIndow title

        JButton button = new JButton("Click me to start the game!"); // Make new button
        button.setPreferredSize(new Dimension(2, 2)); // Button size
        frame.add(button); // Add button to "window" (frame)

        button.addActionListener(new ActionListener() { // Add an action listener to said button, do this when button is clicked
            public void actionPerformed(ActionEvent e) { // Method inside this that runs when button is clicked
                if (idle == true) { // Set idle to false, set waiting to true
                    idle = false;
                    waiting = true;

                    button.setText("Get ready.."); // Change button text
                    button.setBackground(Color.RED); // Change background

                    int rand = (int) ((Math.random() * 4 + 1) * 1000); // Random interval between 1-6
                    Timer timer = new Timer(rand, f -> { // Make a new timer, when that timer ends
                        button.setText("CLICK!!!"); // Change text to Click
                        button.setBackground(Color.GREEN); // Change background
                        startTIme = System.currentTimeMillis(); // Start the stopwatch
                    });
                    timer.setRepeats(false);
                    timer.start();

                } else if (button.getBackground() == Color.GREEN) { // If the current background is green, calculate reactionTime
                    double reactionTime = System.currentTimeMillis() - startTIme;
                    button.setText("Your reaction time is: " + reactionTime + " milliseconds."); // Change text to final output
                    button.setBackground(Color.gray); // Change BG
                    idle = true; // Set idle back to true
                    waiting = false; // Waiting to false
                    // End
                }
            }
        });
        frame.setVisible(true);
    }
}