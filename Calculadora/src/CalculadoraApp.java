import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraApp extends JFrame {

    private JTextField txtNumero1;
    private JTextField txtNumero2;
    private JLabel lblResultado;

    private JButton btnSomar;
    private JButton btnSubtrair;
    private JButton btnMultiplicar;
    private JButton btnDividir;

    private Calculadora calculadora = new Calculadora();

    public CalculadoraApp() {
        setTitle("Calculadora Simples");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(2, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Números"));

        painelEntrada.add(new JLabel("Número 1:"));
        txtNumero1 = new JTextField();
        painelEntrada.add(txtNumero1);

        painelEntrada.add(new JLabel("Número 2:"));
        txtNumero2 = new JTextField();
        painelEntrada.add(txtNumero2);

        // Painel de botões
        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 10, 10));
        painelBotoes.setBorder(BorderFactory.createTitledBorder("Operações"));

        btnSomar      = new JButton("Somar");
        btnSubtrair   = new JButton("Subtrair");
        btnMultiplicar = new JButton("Multiplicar");
        btnDividir    = new JButton("Dividir");

        painelBotoes.add(btnSomar);
        painelBotoes.add(btnSubtrair);
        painelBotoes.add(btnMultiplicar);
        painelBotoes.add(btnDividir);

        // Painel de resultado
        JPanel painelResultado = new JPanel(new BorderLayout());
        painelResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        lblResultado = new JLabel("--");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 16));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        painelResultado.add(lblResultado, BorderLayout.CENTER);

        // Painel principal
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelPrincipal.add(painelEntrada,   BorderLayout.NORTH);
        painelPrincipal.add(painelBotoes,    BorderLayout.CENTER);
        painelPrincipal.add(painelResultado, BorderLayout.SOUTH);

        add(painelPrincipal);

        // Ações dos botões
        btnSomar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                executarOperacao("somar");
            }
        });

        btnSubtrair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                executarOperacao("subtrair");
            }
        });

        btnMultiplicar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                executarOperacao("multiplicar");
            }
        });

        btnDividir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                executarOperacao("dividir");
            }
        });

        setVisible(true);
    }

    private void executarOperacao(String operacao) {
        String texto1 = txtNumero1.getText().trim();
        String texto2 = txtNumero2.getText().trim();

        if (texto1.isEmpty() || texto2.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, preencha os dois campos antes de calcular.",
                "Campos obrigatórios",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double num1 = Double.parseDouble(texto1);
            double num2 = Double.parseDouble(texto2);
            double resultado = 0;
            String simbolo = "";

            switch (operacao) {
                case "somar":
                    resultado = calculadora.somar(num1, num2);
                    simbolo = "+";
                    break;
                case "subtrair":
                    resultado = calculadora.subtrair(num1, num2);
                    simbolo = "-";
                    break;
                case "multiplicar":
                    resultado = calculadora.multiplicar(num1, num2);
                    simbolo = "×";
                    break;
                case "dividir":
                    resultado = calculadora.dividir(num1, num2);
                    simbolo = "÷";
                    break;
            }

            lblResultado.setText(String.format("%.2f %s %.2f = %.2f", num1, simbolo, num2, resultado));

        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erro de cálculo",
                JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Os valores inseridos não são números válidos.",
                "Erro de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CalculadoraApp();
            }
        });
    }
}
