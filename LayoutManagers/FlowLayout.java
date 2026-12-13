
import javax.swing.*;
import java.awt.*;

public class FlowLayout {
    public static void main(String[] args) {
        JFrame f = new JFrame("FlowLayout");

        f.setLayout(new java.awt.FlowLayout());

        f.add(new JButton("Apple"));
        f.add(new JButton("Banana"));
        f.add(new JButton("Mango"));

        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
