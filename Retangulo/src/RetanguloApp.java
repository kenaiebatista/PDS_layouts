import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RetanguloApp extends JFrame {

    private JTextField txtBase;
    private JTextField txtAltura;
    private JLabel lblPerimetro;
    private JLabel lblArea;
    private JButton btnCalcular;

    public RetanguloApp() {
        setTitle("Calculadora de Retângulo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelEntrada = new JPanel(new GridLayout(4, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Dados do Retângulo"));

        painelEntrada.add(new JLabel("Base:"));
        txtBase = new JTextField();
        painelEntrada.add(txtBase);

        painelEntrada.add(new JLabel("Altura:"));
        txtAltura = new JTextField();
        painelEntrada.add(txtAltura);

        btnCalcular = new JButton("Calcular");
        painelEntrada.add(btnCalcular);
        painelEntrada.add(new JLabel());

        JPanel painelResultado = new JPanel(new GridLayout(2, 1, 5, 5));
        painelResultado.setBorder(BorderFactory.createTitledBorder("Resultados"));

        lblPerimetro = new JLabel("Perímetro: --");
        lblPerimetro.setFont(new Font("Arial", Font.BOLD, 13));

        lblArea = new JLabel("Área: --");
        lblArea.setFont(new Font("Arial", Font.BOLD, 13));

        painelResultado.add(lblPerimetro);
        painelResultado.add(lblArea);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelPrincipal.add(painelEntrada, BorderLayout.CENTER);
        painelPrincipal.add(painelResultado, BorderLayout.SOUTH);

        add(painelPrincipal);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        try {
            double base = Double.parseDouble(txtBase.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());

            if (base <= 0 || altura <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Base e altura devem ser valores positivos.",
                    "Valor inválido",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            Retangulo retangulo = new Retangulo(base, altura);

            lblPerimetro.setText(String.format("Perímetro: %.2f", retangulo.calcularPerimetro()));
            lblArea.setText(String.format("Área: %.2f", retangulo.calcularArea()));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Por favor, insira valores numéricos válidos.",
                "Erro de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RetanguloApp();
            }
        });
    }
}
