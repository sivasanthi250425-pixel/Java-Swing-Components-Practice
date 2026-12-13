
import javax.swing.*;

public class SwingBasics {
    public static void main(String[] args) {
        JFrame f = new JFrame("My First Swing App");

        JLabel label = new JLabel("Welcome to Java Swing!");
        JButton button = new JButton("Click Me");

        f.setLayout(new java.awt.FlowLayout());
        f.add(label);
        f.add(button);

        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
