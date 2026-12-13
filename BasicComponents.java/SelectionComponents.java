
import javax.swing.*;
import java.awt.*;

public class SelectionComponents {
    public static void main(String[] args) {
        JFrame f = new JFrame("Selection Components");
        f.setLayout(new FlowLayout());

        JCheckBox c1 = new JCheckBox("Java");
        JCheckBox c2 = new JCheckBox("Python");

        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);

        f.add(new JLabel("Languages:"));
        f.add(c1);
        f.add(c2);

        f.add(new JLabel("Gender:"));
        f.add(r1);
        f.add(r2);

        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
