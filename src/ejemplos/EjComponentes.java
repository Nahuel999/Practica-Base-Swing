package ejemplos;

import javax.swing.*;
import java.awt.*;

public class EjComponentes extends JFrame {

    public EjComponentes() {
        super("Componentes Swing - UDA");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container cp = getContentPane();
        cp.setLayout(new GridLayout(6, 1, 5, 5));

        // JLabel
        JLabel label = new JLabel("  Ingresá tu nombre:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cp.add(label);

        // JTextField
        JTextField texto = new JTextField("Escribí acá...");
        texto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cp.add(texto);

        // JCheckBox
        JCheckBox check = new JCheckBox("Acepto los términos y condiciones");
        check.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cp.add(check);

        // JRadioButton
        JRadioButton rb1 = new JRadioButton("Estudiante");
        JRadioButton rb2 = new JRadioButton("Docente");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rb1);
        grupo.add(rb2);
        JPanel panelRadio = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRadio.add(rb1);
        panelRadio.add(rb2);
        cp.add(panelRadio);

        // JButton
        JButton boton = new JButton("Confirmar");
        boton.setBackground(new Color(30, 100, 200));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Nombre: " + texto.getText() +
                "\nAceptó términos: " + check.isSelected() +
                "\nRol: " + (rb1.isSelected() ? "Estudiante" : rb2.isSelected() ? "Docente" : "Sin selección")));
        cp.add(boton);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjComponentes().setVisible(true));
    }
}