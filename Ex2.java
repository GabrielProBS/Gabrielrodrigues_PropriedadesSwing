import javax.swing.*;
import java.awt.*;

public class Ex2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Abas de Controle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        JTabbedPane abas = new JTabbedPane();

        //Aba 1: Configurações
        JPanel configuracoes = new JPanel();
        configuracoes.add(new JLabel("Bem-vindo às Configurações!"));
        abas.addTab("Configurações",configuracoes);

        JPanel perfil = new JPanel();
        perfil.add(new JTextField(20));
        perfil.setBackground(Color.BLUE);
        abas.addTab("Perfil", perfil);
        
        JPanel ajuda = new JPanel();
        JTextArea textArea = new JTextArea(10, 20);
        textArea.setText("Digite as suas dúvidas aqui");
        textArea.setPreferredSize(new Dimension(10, 20)); //Define o tamanho preferido do JTextArea
        textArea.setLineWrap(true); //Permite quebra de linhas automáticas
        textArea.setWrapStyleWord(true); //Permite quebra de linhas com palavras, ou seja, não quebra no meio de uma palavra
        ajuda.add(textArea);
        abas.addTab("Ajuda", ajuda);


        frame.add(abas);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
