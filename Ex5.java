import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex5 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("JRadioButton & ButtonGroup");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JRadioButton masculino = new JRadioButton("Masculino");
        JRadioButton feminino = new JRadioButton("Feminino");
        JRadioButton outro = new JRadioButton("Outro");

        ButtonGroup group = new ButtonGroup();
        group.add(masculino);
        group.add(feminino);
        group.add(outro);

        JLabel resultado = new JLabel("");

        JButton salvar = new JButton("Salvar escolha");
         salvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!masculino.isSelected() && !feminino.isSelected() && !outro.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Por favor, selecione uma opção.");
                } else if (masculino.isSelected()) {
                    resultado.setText("Você selecionou Masculino.");
                } else if (feminino.isSelected()) {
                    resultado.setText("Você selecionou Feminino.");
                } else {
                    resultado.setText("Você selecionou Outro.");
                }
            }
         });
        panel.add(masculino);
        panel.add(feminino);
        panel.add(outro);
        panel.add(salvar);
        panel.add(resultado);

        frame.add(panel);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
