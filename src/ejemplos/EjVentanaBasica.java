package ejemplos;

import javax.swing.*;
import java.awt.*;

public class EjVentanaBasica extends JFrame {

    public EjVentanaBasica() {
        super("Mi Primera Ventana - UDA");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Fondo personalizado
        getContentPane().setBackground(new Color(30, 60, 120));

        JLabel label = new JLabel("¡Bienvenido a Swing!", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(Color.WHITE);
        add(label);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjVentanaBasica().setVisible(true));
    }
}