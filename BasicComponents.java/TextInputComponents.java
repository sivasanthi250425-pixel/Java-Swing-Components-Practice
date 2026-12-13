
import javax.swing.*;
import java.awt.*;

public class TextInputComponents {
    public static void main(String[] args) {
        JFrame f = new JFrame("Text Input Components");
        f.setLayout(new FlowLayout());

        JTextField name = new JTextField(15);
        JPasswordField password = new JPasswordField(15);

        f.add(new JLabel("Name:"));
        f.add(name);

        f.add(new JLabel("Password:"));
        f.add(password);

        JButton button = new JButton("Submit");

        button.addActionListener(e -> {
            String n = name.getText();
            JOptionPane.showMessageDialog(f, "Welcome " + n);
        });

        f.add(button);

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
