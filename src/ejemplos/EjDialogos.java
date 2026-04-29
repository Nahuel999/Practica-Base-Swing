package ejemplos;

import javax.swing.*;
import java.awt.*;

public class EjDialogos extends JFrame {

    public EjDialogos() {
        super("Diálogos Predefinidos - UDA");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container cp = getContentPane();
        cp.setLayout(new GridLayout(4, 1, 5, 5));

        // Botón 1 - showMessageDialog
        JButton btnMensaje = new JButton("Mostrar Mensaje");
        btnMensaje.setBackground(new Color(30, 100, 200));
        btnMensaje.setForeground(Color.WHITE);
        btnMensaje.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnMensaje.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Este es un mensaje informativo.",
                "Información",
                JOptionPane.INFORMATION_MESSAGE));
        cp.add(btnMensaje);

        // Botón 2 - showInputDialog
        JButton btnInput = new JButton("Pedir Nombre");
        btnInput.setBackground(new Color(200, 130, 30));
        btnInput.setForeground(Color.WHITE);
        btnInput.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnInput.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this,
                "¿Cuál es tu nombre?", "Tu nombre");
            if (nombre != null && !nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "¡Hola, " + nombre + "!",
                    "Saludo",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        cp.add(btnInput);

        // Botón 3 - showConfirmDialog
        JButton btnConfirm = new JButton("Confirmar Acción");
        btnConfirm.setBackground(new Color(30, 130, 50));
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnConfirm.addActionListener(e -> {
            int resp = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de continuar?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            if (resp == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "¡Confirmado!");
            } else {
                JOptionPane.showMessageDialog(this, "Cancelado.", "Info", JOptionPane.WARNING_MESSAGE);
            }
        });
        cp.add(btnConfirm);

        // Botón 4 - showMessageDialog ERROR
        JButton btnError = new JButton("Mostrar Error");
        btnError.setBackground(new Color(180, 30, 30));
        btnError.setForeground(Color.WHITE);
        btnError.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnError.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Ocurrió un error inesperado.",
                "Error",
                JOptionPane.ERROR_MESSAGE));
        cp.add(btnError);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjDialogos().setVisible(true));
    }
}