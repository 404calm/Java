import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class Main extends JFrame {
    private BibliotecaArchivo bibliotecaGestor;

    public Main() {
        bibliotecaGestor = new BibliotecaArchivo();
        configurar();
        componentes();

    }

    private void configurar() {
        setTitle("Biblioteca");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void componentes() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JToolBar barraSuperior = new JToolBar();
        JButton agregarLibro = new JButton("Añadir libro");
        JButton nuevoPrestamo = new JButton("Nuevo préstamo");
        JButton devolver = new JButton("Devolver");
        JButton verPrestamos = new JButton("Ver préstamos");
        JButton guardar = new JButton("Guardar");

        // North
        barraSuperior.add(agregarLibro);
        barraSuperior.add(nuevoPrestamo);
        barraSuperior.add(devolver);
        barraSuperior.add(verPrestamos);
        barraSuperior.add(guardar);
        mainPanel.add(barraSuperior, BorderLayout.NORTH);

        // South
        JLabel estado = new JLabel("");
        mainPanel.add(estado, BorderLayout.SOUTH);

        // Center
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel centroIzq = new JPanel(new GridLayout(3, 2));
        centroIzq.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centroIzq.add(new JLabel("Total libros"));
        JTextArea total = new JTextArea();
        total.setEditable(false);
        centroIzq.add(total);
        centroIzq.add(new JLabel("Libros disponibles"));
        JTextArea disponibles = new JTextArea();
        disponibles.setEditable(false);
        centroIzq.add(disponibles);
        centroIzq.add(new JLabel("Libros prestados"));
        JTextArea prestados = new JTextArea();
        prestados.setEditable(false);
        centroIzq.add(prestados);
        panelCentral.add(centroIzq, BorderLayout.WEST);

        DefaultTableModel tablaResultados = new DefaultTableModel(
                new String[] { "ID", "Título", "Género", "Año", "Estado" }, 0);
        JTable tabla = new JTable(tablaResultados);
        JScrollPane centroDcha = new JScrollPane(tabla);

        panelCentral.add(centroDcha, BorderLayout.CENTER);

        mainPanel.add(panelCentral, BorderLayout.CENTER);

        add(mainPanel);

        agregarLibro.addActionListener(e -> accionAnyadirLibro());
        nuevoPrestamo.addActionListener(e -> accionNuevoPrestamo());
        devolver.addActionListener(e -> accionDevolver());
        verPrestamos.addActionListener(e -> accionVerPrestamos());
        guardar.addActionListener(e -> actualizarTabla());
    }


    public void actualizarTabla() {
    }

    private void actualizarResumen() {
    }

    private void accionAnyadirLibro() {

    }

    private void accionNuevoPrestamo() {
    }
    // Debe pedir socio, DNI, ID del libro y días.
    // Debe validar disponibilidad antes de registrar.

    private void accionDevolver() {

    }

    private void accionVerPrestamos() {

    }

}
