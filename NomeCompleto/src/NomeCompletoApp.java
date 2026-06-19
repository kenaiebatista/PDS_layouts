import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NomeCompletoApp extends JFrame {

    private JTextField txtNome;
    private JTextField txtSobrenome;
    private JLabel lblNomeCompleto;
    private JButton btnExibir;

    public NomeCompletoApp() {
        setTitle("Nome Completo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 230);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridLayout(5, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        painel.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painel.add(txtNome);

        painel.add(new JLabel("Sobrenome:"));
        txtSobrenome = new JTextField();
        painel.add(txtSobrenome);

        btnExibir = new JButton("Exibir Nome Completo");
        painel.add(btnExibir);

        lblNomeCompleto = new JLabel("Nome completo: --");
        lblNomeCompleto.setFont(new Font("Arial", Font.BOLD, 14));
        lblNomeCompleto.setHorizontalAlignment(SwingConstants.CENTER);

        btnExibir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exibirNome();
            }
        });

        txtSobrenome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exibirNome();
            }
        });

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelPrincipal.add(painel, BorderLayout.CENTER);
        painelPrincipal.add(lblNomeCompleto, BorderLayout.SOUTH);

        add(painelPrincipal);
        setVisible(true);
    }

    private void exibirNome() {
        String nome = txtNome.getText().trim();
        String sobrenome = txtSobrenome.getText().trim();

        if (nome.isEmpty() || sobrenome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, preencha o nome e o sobrenome.",
                "Campos obrigatórios",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Nome nomeObj = new Nome();
        String nomeCompleto = nomeObj.montarNomeCompleto(nome, sobrenome);
        lblNomeCompleto.setText("Nome completo: " + nomeCompleto);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new NomeCompletoApp();
            }
        });
    }
}
