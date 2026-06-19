import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConversaoTemperatura extends JFrame {

    private JTextField txtFahrenheit;
    private JLabel lblResultado;
    private JButton btnConverter;

    public ConversaoTemperatura() {
        setTitle("Conversão de Temperatura");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridLayout(4, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        painel.add(new JLabel("Temperatura em Fahrenheit:"));

        txtFahrenheit = new JTextField();
        painel.add(txtFahrenheit);

        btnConverter = new JButton("Converter");
        painel.add(btnConverter);

        lblResultado = new JLabel("Resultado em Celsius: --");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        painel.add(lblResultado);

        btnConverter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                converter();
            }
        });

        txtFahrenheit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                converter();
            }
        });

        add(painel);
        setVisible(true);
    }

    private void converter() {
        try {
            double fahrenheit = Double.parseDouble(txtFahrenheit.getText().trim());
            Conversao conversao = new Conversao();
            double celsius = conversao.calcularTemperatura(fahrenheit);
            lblResultado.setText(String.format("Resultado em Celsius: %.2f °C", celsius));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Por favor, insira um valor numérico válido.",
                "Erro de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ConversaoTemperatura();
            }
        });
    }
}
