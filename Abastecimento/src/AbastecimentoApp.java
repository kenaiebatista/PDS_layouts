import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AbastecimentoApp extends JFrame {

    private JTextField txtPrecoLitro;
    private JTextField txtValorPagamento;
    private JLabel lblResultado;
    private JButton btnCalcular;

    public AbastecimentoApp() {
        setTitle("Calculadora de Abastecimento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 260);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelEntrada = new JPanel(new GridLayout(4, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Dados do Abastecimento"));

        painelEntrada.add(new JLabel("Preço por litro (R$):"));
        txtPrecoLitro = new JTextField();
        painelEntrada.add(txtPrecoLitro);

        painelEntrada.add(new JLabel("Valor a pagar (R$):"));
        txtValorPagamento = new JTextField();
        painelEntrada.add(txtValorPagamento);

        btnCalcular = new JButton("Calcular");
        painelEntrada.add(btnCalcular);
        painelEntrada.add(new JLabel());

        JPanel painelResultado = new JPanel(new BorderLayout());
        painelResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        lblResultado = new JLabel("Quantidade de litros: --");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        painelResultado.add(lblResultado, BorderLayout.CENTER);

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

        txtValorPagamento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        try {
            double precoPorLitro = Double.parseDouble(txtPrecoLitro.getText().trim());
            double valorPagamento = Double.parseDouble(txtValorPagamento.getText().trim());

            if (precoPorLitro <= 0 || valorPagamento <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Os valores devem ser maiores que zero.",
                    "Valor inválido",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            Combustivel combustivel = new Combustivel();
            double litros = combustivel.calcularLitros(valorPagamento, precoPorLitro);

            lblResultado.setText(String.format("Quantidade de litros: %.3f L", litros));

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
                new AbastecimentoApp();
            }
        });
    }
}
