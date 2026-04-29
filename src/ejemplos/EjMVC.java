package ejemplos;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class EjMVC extends JFrame {

    // ── MODELO ──────────────────────────────────────
    static class ModeloContactos {
        private ArrayList<String> contactos = new ArrayList<>();
        private ArrayList<Runnable> vistas = new ArrayList<>();

        public void agregarVista(Runnable v) { vistas.add(v); }

        private void notificarVistas() { vistas.forEach(Runnable::run); }

        public void agregar(String nombre) {
            if (!nombre.trim().isEmpty()) {
                contactos.add(nombre.trim());
                notificarVistas();
            }
        }

        public void eliminarUltimo() {
            if (!contactos.isEmpty()) {
                contactos.remove(contactos.size() - 1);
                notificarVistas();
            }
        }

        public ArrayList<String> getContactos() { return contactos; }
        public int getCantidad() { return contactos.size(); }
    }

    // ── VISTA + CONTROLADOR ─────────────────────────
    public EjMVC() {
        super("Arquitectura MVC - UDA");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ModeloContactos modelo = new ModeloContactos();

        // Componentes de la vista
        JTextField txtNombre = new JTextField(15);
        JButton btnAgregar  = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar último");
        JLabel  lblCantidad = new JLabel("Total: 0 contactos");
        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> lista = new JList<>(listModel);
        lista.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Registrar vista en el modelo
        modelo.agregarVista(() -> {
            listModel.clear();
            modelo.getContactos().forEach(listModel::addElement);
            lblCantidad.setText("Total: " + modelo.getCantidad() + " contactos");
        });

        // Controlador - botón agregar
        btnAgregar.setBackground(new Color(30, 100, 200));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.addActionListener(e -> {
            modelo.agregar(txtNombre.getText());
            txtNombre.setText("");
            txtNombre.requestFocus();
        });

        // Controlador - botón eliminar
        btnEliminar.setBackground(new Color(180, 30, 30));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.addActionListener(e -> modelo.eliminarUltimo());

        // Armar la UI
        JPanel panelTop = new JPanel(new FlowLayout());
        panelTop.add(new JLabel("Nombre:"));
        panelTop.add(txtNombre);
        panelTop.add(btnAgregar);
        panelTop.add(btnEliminar);

        JPanel panelBottom = new JPanel(new FlowLayout());
        lblCantidad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panelBottom.add(lblCantidad);

        JLabel titulo = new JLabel("Lista de Contactos - MVC", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);
        titulo.setBackground(new Color(30, 60, 120));
        titulo.setOpaque(true);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(5, 5));
        cp.add(titulo, BorderLayout.NORTH);
        cp.add(panelTop, BorderLayout.CENTER);
        cp.add(new JScrollPane(lista), BorderLayout.EAST);
        cp.add(panelBottom, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EjMVC().setVisible(true));
    }
}