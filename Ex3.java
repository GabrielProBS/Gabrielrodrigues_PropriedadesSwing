import javax.swing.*;
import java.awt.*;

public class Ex3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ScrollPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        JScrollPane scrollPane = new JScrollPane();
        JTextArea textArea = new JTextArea(10, 30);
        textArea.setText("Java Swing é usado para interfaces gráficas");
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(Color.LIGHT_GRAY);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        scrollPane.setViewportView(textArea);
        scrollPane.add(textArea);

        frame.add(scrollPane);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
