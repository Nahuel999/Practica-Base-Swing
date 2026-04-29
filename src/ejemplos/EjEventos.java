package ejemplos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EjEventos extends JFrame {

    private JTextField txtNombre;
    private JLabel lblContador;
    private int contador = 0;

    public EjEventos() {
        super("Manejo de Eventos - UDA");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container cp = getContentPane();
        cp.setLayout(new GridLayout(4, 1, 5, 5));

        // Fila 1 - Saludo
        JPanel p1 = new JPanel(new FlowLayout());
        txtNombre = new JTextField(15);
        JButton btnSaludar = new JButton("Saludar");
        btnSaludar.setBackground(new Color(30, 100, 200));
        btnSaludar.setForeground(Color.WHITE);
        btnSaludar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresá tu nombre!", "Aviso", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "¡Hola, " + nombre + "!", "Saludo", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        p1.add(new JLabel("Nombre:"));
        p1.add(txtNombre);
        p1.add(btnSaludar);
        cp.add(p1);

        // Fila 2 - Contador
        JPanel p2 = new JPanel(new FlowLayout());
        lblContador = new JLabel("Clicks: 0");
        lblContador.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JButton btnContar = new JButton("Hacer click");
        btnContar.addActionListener(e -> {
            contador++;
            lblContador.setText("Clicks: " + contador);
            if (contador == 10) {
                JOptionPane.showMessageDialog(this, "¡Llegaste a 10 clicks!");
                contador = 0;
                lblContador.setText("Clicks: 0");
            }
        });
        p2.add(btnContar);
        p2.add(lblContador);
        cp.add(p2);

        // Fila 3 - Cambio de color
        JPanel p3 = new JPanel(new FlowLayout());
        JButton btnRojo = new JButton("Rojo");
        JButton btnVerde = new JButton("Verde");
        JButton btnAzul = new JButton("Azul");
        btnRojo.addActionListener(e -> cp.setBackground(new Color(255, 180, 180)));
        btnVerde.addActionListener(e -> cp.setBackground(new Color(180, 255, 180)));
        btnAzul.addActionListener(e -> cp.setBackground(new Color(180, 180, 255)));
        p3.add(new JLabel("Color de fondo:"));
        p3.add(btnRojo);
        p3.add(btnVerde);
        p3.add(btnAzul);
        cp.add(p3);

        // Fila 4 - Mouse listener
        JPanel p4 = new JPanel(new FlowLayout());
        JLabel lblMouse = new JLabel("Pasá el mouse por acá →");
        JButton btnHover = new JButton("Hover me!");
        btnHover.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btnHover.setBackground(Color.YELLOW); }
            public void mouseExited(MouseEvent e)  { btnHover.setBackground(null); }
        });
        p4.add(lblMouse);
        p4.add(btnHover);
        cp.add(p4);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjEventos().setVisible(true));
    }
}