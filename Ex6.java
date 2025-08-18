import javax.swing.*;
import java.awt.*;

public class Ex6 extends JFrame {
    public Ex6() {
    super("JSplitPane");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(500, 400);
    setLocationRelativeTo(null);

    JPanel painelE = new JPanel();
    painelE.setBackground(Color.RED);
    painelE.add(new JLabel("Esquerda"));

    JPanel painelD = new JPanel();
    painelD.setBackground(Color.BLUE);
    painelD.add(new JLabel("Direita"));

    JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelE, painelD);
    splitPane.setDividerLocation(200); //40% do frame :)
    splitPane.setDividerSize(10);

    add(splitPane);
    setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater (()-> new Ex6());
    }
}
