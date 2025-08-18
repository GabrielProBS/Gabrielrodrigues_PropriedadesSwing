import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Ex7 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("JComboBox");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        JPanel panel = new JPanel();

        JComboBox<String> escolha = new JComboBox<>();
        escolha.addItem("Brasil");
        escolha.addItem("Argentina");
        escolha.addItem("Chile");
        escolha.setSelectedIndex(1);

        JLabel resultado = new JLabel("Você escolheu: Argentina");

        escolha.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selecionado = (String) escolha.getSelectedItem();
                    resultado.setText("Você escolheu: " + selecionado);
                }
            }
        });

        panel.add(escolha);
        panel.add(resultado);
        frame.add(panel);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}