import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MediaAlunoApp extends JFrame {

    private JTextField txtNome;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JLabel lblMedia;
    private JLabel lblSituacao;
    private JButton btnCalcular;

    public MediaAlunoApp() {
        setTitle("Média Final do Aluno");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(4, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Dados do Aluno"));

        painelEntrada.add(new JLabel("Nome do aluno:"));
        txtNome = new JTextField();
        painelEntrada.add(txtNome);

        painelEntrada.add(new JLabel("Nota 1:"));
        txtNota1 = new JTextField();
        painelEntrada.add(txtNota1);

        painelEntrada.add(new JLabel("Nota 2:"));
        txtNota2 = new JTextField();
        painelEntrada.add(txtNota2);

        btnCalcular = new JButton("Calcular Média");
        painelEntrada.add(btnCalcular);
        painelEntrada.add(new JLabel());

        // Painel de resultado
        JPanel painelResultado = new JPanel(new GridLayout(2, 1, 5, 5));
        painelResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        lblMedia = new JLabel("Média: --");
        lblMedia.setFont(new Font("Arial", Font.BOLD, 14));
        lblMedia.setHorizontalAlignment(SwingConstants.CENTER);

        lblSituacao = new JLabel("Situação: --");
        lblSituacao.setFont(new Font("Arial", Font.BOLD, 14));
        lblSituacao.setHorizontalAlignment(SwingConstants.CENTER);

        painelResultado.add(lblMedia);
        painelResultado.add(lblSituacao);

        // Painel principal
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelPrincipal.add(painelEntrada,   BorderLayout.CENTER);
        painelPrincipal.add(painelResultado, BorderLayout.SOUTH);

        add(painelPrincipal);

        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        String nome  = txtNome.getText().trim();
        String sNota1 = txtNota1.getText().trim();
        String sNota2 = txtNota2.getText().trim();

        if (nome.isEmpty() || sNota1.isEmpty() || sNota2.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, preencha todos os campos.",
                "Campos obrigatórios",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double nota1 = Double.parseDouble(sNota1);
            double nota2 = Double.parseDouble(sNota2);

            if (nota1 < 0 || nota1 > 10 || nota2 < 0 || nota2 > 10) {
                JOptionPane.showMessageDialog(this,
                    "As notas devem estar entre 0 e 10.",
                    "Valor inválido",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            Aluno aluno = new Aluno(nome, nota1, nota2);
            double media     = aluno.calcularMedia();
            String situacao  = aluno.getSituacao();

            lblMedia.setText(String.format("Média de %s: %.1f", aluno.getNome(), media));

            lblSituacao.setText("Situação: " + situacao);
            lblSituacao.setForeground(situacao.equals("Aprovado") ? new Color(0, 130, 0) : Color.RED);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "As notas devem ser valores numéricos válidos.",
                "Erro de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MediaAlunoApp();
            }
        });
    }
}
