package GUI;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {

    private JFrame frmPrincipal;
    private JTextField textJuros;
    private JTextField textAnos;
    private JTextField textDeposito;
    private JTextField textTotal;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Principal window = new Principal();
                window.frmPrincipal.setVisible(true);
                
                
              

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Principal() {
        initialize(); //FUNÇÃO QUE EXECUTA NO PRINCIPAL
        
        this.frmPrincipal.setTitle("Novo Nome");
        

        
        
    }

    private void initialize() {
        frmPrincipal = new JFrame();
        frmPrincipal.setBackground(new Color(255, 213, 234));
        frmPrincipal.setTitle("Tela Principal");
        frmPrincipal.getContentPane().setBackground(new Color(255, 182, 193));
        frmPrincipal.setBounds(100, 100, 450, 300);
        frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmPrincipal.getContentPane().setLayout(null);

        // Botão para calcular poupança
        JButton btnClique = new JButton("Ok");
        btnClique.setFont(new Font("Serif", Font.PLAIN, 13));
        btnClique.setBounds(175, 224, 225, 26);
        frmPrincipal.getContentPane().add(btnClique);

        // Botão para somar dois números
        JButton btnSomar = new JButton("Somar");
        btnSomar.setBounds(31, 224, 120, 26);
        frmPrincipal.getContentPane().add(btnSomar);

        // Labels
        JLabel lblJuros = new JLabel("Juros ao mês %:");
        lblJuros.setFont(new Font("Serif", Font.PLAIN, 13));
        lblJuros.setHorizontalAlignment(SwingConstants.RIGHT);
        lblJuros.setBounds(31, 38, 120, 26);
        frmPrincipal.getContentPane().add(lblJuros);

        JLabel lblNumAnos = new JLabel("Num. de anos:");
        lblNumAnos.setHorizontalAlignment(SwingConstants.RIGHT);
        lblNumAnos.setFont(new Font("Serif", Font.PLAIN, 13));
        lblNumAnos.setBounds(31, 81, 120, 26);
        frmPrincipal.getContentPane().add(lblNumAnos);

        JLabel lblDeposito = new JLabel("Depósito mensal R$:");
        lblDeposito.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDeposito.setFont(new Font("Serif", Font.PLAIN, 13));
        lblDeposito.setBounds(11, 124, 140, 26);
        frmPrincipal.getContentPane().add(lblDeposito);

        JLabel lblTotalPoupado = new JLabel("Total poupado R$:");
        lblTotalPoupado.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotalPoupado.setFont(new Font("Serif", Font.PLAIN, 13));
        lblTotalPoupado.setBounds(11, 167, 140, 26);
        frmPrincipal.getContentPane().add(lblTotalPoupado);

        // Campos de texto
        textJuros = new JTextField();
        textJuros.setBounds(187, 38, 225, 26);
        frmPrincipal.getContentPane().add(textJuros);
        textJuros.setColumns(10);

        textAnos = new JTextField();
        textAnos.setBounds(187, 80, 225, 26);
        frmPrincipal.getContentPane().add(textAnos);
        textAnos.setColumns(10);

        textDeposito = new JTextField();
        textDeposito.setBounds(187, 123, 225, 26);
        frmPrincipal.getContentPane().add(textDeposito);
        textDeposito.setColumns(10);

        textTotal = new JTextField();
        textTotal.setEnabled(false);
        textTotal.setBounds(187, 166, 225, 26);
        frmPrincipal.getContentPane().add(textTotal);
        textTotal.setColumns(10);
        textTotal.setEditable(false);

        // Ação do botão "Ok" (calcular poupança)
        btnClique.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double juros = Double.parseDouble(textJuros.getText());
                    int anos = Integer.parseInt(textAnos.getText());
                    double deposito = Double.parseDouble(textDeposito.getText());
                    double total = 0;

                    double taxa = juros / 100;
                    int meses = anos * 12;

                    for (int m = 1; m <= meses; m++) {
                        total = total * (1 + taxa);
                        total += deposito;
                    }

                    textTotal.setText(String.format("%.2f", total));
                    JOptionPane.showMessageDialog(null,
                            "Total poupado após " + anos + " anos: R$ " + String.format("%.2f", total),
                            "Resultado", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Digite valores válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Ação do botão "Somar" (pedir dois números e mostrar soma)
        btnSomar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                	
                	double num1, num2, soma;
                    num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
                    num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
                    soma = num1 + num2;

                    JOptionPane.showMessageDialog(null, "Resultado: " + soma, "Soma", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Digite números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
