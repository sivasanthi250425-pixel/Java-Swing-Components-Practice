
import javax.swing.*;
import java.awt.*;

public class TextAreaExample {
    public static void main(String[] args) {
        JFrame f = new JFrame("TextArea Example");
        f.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter Your Feedback:");

        JTextArea area = new JTextArea(5, 20);
        JScrollPane scroll = new JScrollPane(area);

        JButton button = new JButton("Submit");

        button.addActionListener(e -> {
            String feedback = area.getText();
            JOptionPane.showMessageDialog(f, feedback);
        });

        f.add(label);
        f.add(scroll);
        f.add(button);

        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
