package client;

import service.ICalculatrice;
import service.CalculatriceService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatriceClient extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtA = new JTextField(5);
    private JTextField txtB = new JTextField(5);
    private JLabel lblResult = new JLabel("Résultat : ");

    private JButton btnSomme = new JButton("Additionner");
    private JButton btnSoustraction = new JButton("Soustraire");
    private JButton btnMultiplication = new JButton("Multiplier");
    private JButton btnDivision = new JButton("Diviser");

    public CalculatriceClient() {
        setTitle("Calculatrice SOAP");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel();

        panel.add(new JLabel("A:"));
        panel.add(txtA);
        panel.add(new JLabel("B:"));
        panel.add(txtB);

        panel.add(btnSomme);
        panel.add(btnSoustraction);
        panel.add(btnMultiplication);
        panel.add(btnDivision);

        panel.add(lblResult);

        add(panel);

        // Actions pour les boutons
        btnSomme.addActionListener(e -> invokeService("somme"));
        btnSoustraction.addActionListener(e -> invokeService("soustraction"));
        btnMultiplication.addActionListener(e -> invokeService("multiplication"));
        btnDivision.addActionListener(e -> invokeService("division"));

        setSize(650, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void invokeService(String operation) {
        try {
            double a = Double.parseDouble(txtA.getText());
            double b = Double.parseDouble(txtB.getText());

            CalculatriceService service = new CalculatriceService();
            ICalculatrice port = service.getCalculatricePort();

            double result = 0;
            switch (operation) {
                case "somme":
                    result = port.somme(a, b);
                    break;
                case "soustraction":
                    result = port.soustraction(a, b);
                    break;
                case "multiplication":
                    result = port.multiplication(a, b);
                    break;
                case "division":
                    result = port.division(a, b);
                    break;
                default:
                    lblResult.setText("Opération inconnue");
                    return;
            }
            lblResult.setText("Résultat : " + result);
        } catch (NumberFormatException ex) {
            lblResult.setText("Entrée non valide !");
        } catch (ArithmeticException ex) {
            lblResult.setText("Erreur : " + ex.getMessage());
        } catch (Exception ex) {
            lblResult.setText("Erreur de connexion : " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatriceClient());
    }
}
