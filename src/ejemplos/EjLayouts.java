package ejemplos;

import javax.swing.*;
import java.awt.*;

public class EjLayouts extends JFrame {

    public EjLayouts() {
        super("Layouts - UDA");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel NORTH - FlowLayout
        JPanel panelNorth = new JPanel(new FlowLayout());
        panelNorth.setBackground(new Color(30, 100, 200));
        panelNorth.add(new JLabel("FlowLayout:"));
        panelNorth.add(new JButton("Boton 1"));
        panelNorth.add(new JButton("Boton 2"));
        panelNorth.add(new JButton("Boton 3"));

        // Panel CENTER - GridLayout (calculadora)
        JPanel panelCenter = new JPanel(new GridLayout(4, 3, 4, 4));
        panelCenter.setBackground(new Color(245, 247, 250));
        String[] teclas = {"7","8","9","4","5","6","1","2","3","*","0","#"};
        for (String t : teclas) {
            JButton b = new JButton(t);
            b.setFont(new Font("Segoe UI", Font.BOLD, 16));
            panelCenter.add(b);
        }

        // Panel SOUTH - formulario con JPanel anidado
        JPanel panelSouth = new JPanel(new FlowLayout());
        panelSouth.setBackground(new Color(200, 220, 255));
        panelSouth.add(new JLabel("Nombre:"));
        panelSouth.add(new JTextField(10));
        panelSouth.add(new JButton("Buscar"));

        // Panel EAST - BorderLayout
        JPanel panelEast = new JPanel(new GridLayout(3, 1));
        panelEast.setBackground(new Color(255, 220, 180));
        panelEast.add(new JButton("Norte"));
        panelEast.add(new JButton("Centro"));
        panelEast.add(new JButton("Sur"));

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(5, 5));
        cp.add(panelNorth, BorderLayout.NORTH);
        cp.add(panelCenter, BorderLayout.CENTER);
        cp.add(panelSouth, BorderLayout.SOUTH);
        cp.add(panelEast, BorderLayout.EAST);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjLayouts().setVisible(true));
    }
}