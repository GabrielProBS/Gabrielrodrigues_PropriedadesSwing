import javax.swing.*;
import java.awt.*;
import javax.swing.text.MaskFormatter;

public class Ex4 extends JFrame {

    public Ex4() throws Exception {
        super("MaskFormatter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);

        //Utilizei o GridLayout para empilhar os componentes
        setLayout(new GridLayout(4, 2, 10, 10));
        MaskFormatter dataMascara = new MaskFormatter("##/##/####");
        dataMascara.setPlaceholderCharacter('_');
        JFormattedTextField campoDataF = new JFormattedTextField(dataMascara);
        campoDataF.setColumns(10);
        JLabel dataTexto = new JLabel("Data de Nascimento:");
        add(dataTexto);
        add(campoDataF);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    public static void main (String[] args) throws Exception {
        SwingUtilities.invokeLater(() ->{
        try {
            new Ex4();
        } catch (Exception e) {
            e.printStackTrace();
        }
        });
    }
}
