import javax.swing.*;
import java.awt.*;

public class Ex1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Painel de controle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        JButton botao = new JButton("Clique aqui");
        botao.setBackground(Color.YELLOW);

        JPanel painel = new JPanel();
        painel.setBackground(Color.GREEN);
        painel.add(botao);
        painel.setBorder(BorderFactory.createTitledBorder("Painel de Controle")); //Painel com título de borda

        frame.add(painel);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}