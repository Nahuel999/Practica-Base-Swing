package ejemplos;

import javax.swing.*;
import java.awt.*;

public class EjGraficos extends JFrame {

    static class PanelDibujo extends JPanel {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Fondo degradado
            GradientPaint fondo = new GradientPaint(0, 0, new Color(135, 206, 250), 0, getHeight(), new Color(255, 255, 200));
            g2.setPaint(fondo);
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Sol
            g2.setColor(new Color(255, 200, 0));
            g2.fillOval(150, 80, 180, 180);

            // Rayos del sol
            g2.setColor(new Color(255, 180, 0));
            g2.setStroke(new BasicStroke(3));
            for (double d = 0; d < 2 * Math.PI; d += 0.3) {
                int x1 = (int) (240 + 95 * Math.cos(d));
                int y1 = (int) (170 + 95 * Math.sin(d));
                int x2 = (int) (240 + 120 * Math.cos(d));
                int y2 = (int) (170 + 120 * Math.sin(d));
                g2.drawLine(x1, y1, x2, y2);
            }

            // Ojos
            g2.setColor(Color.BLACK);
            g2.fillOval(200, 130, 20, 20);
            g2.fillOval(260, 130, 20, 20);

            // Sonrisa
            g2.setStroke(new BasicStroke(3));
            g2.drawArc(200, 170, 80, 50, 200, 140);

            // Nubes
            g2.setColor(Color.WHITE);
            g2.fillOval(30, 60, 80, 40);
            g2.fillOval(50, 50, 80, 40);
            g2.fillOval(70, 60, 60, 35);

            g2.fillOval(350, 40, 80, 40);
            g2.fillOval(370, 30, 80, 40);
            g2.fillOval(390, 40, 60, 35);

            // Pasto
            g2.setColor(new Color(80, 180, 80));
            g2.fillRect(0, 300, getWidth(), getHeight() - 300);

            // Título
            g2.setColor(new Color(30, 60, 120));
            g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
            g2.drawString("Dibujo con paintComponent - UDA PrgAv", 80, 370);
        }
    }

    public EjGraficos() {
        super("Dibujo de Gráficos - UDA");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new PanelDibujo());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjGraficos().setVisible(true));
    }
}