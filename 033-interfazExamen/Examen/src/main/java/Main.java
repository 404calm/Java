import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

public class Main extends JFrame {
    private VideoclubBD videoclub;
    private JMenuBar menu;

    private JMenu ventanaPeliculas;
    private JMenuItem verCatalogo;
    private JMenuItem agregarPelicula;
    private JTextField tituloField;
    private JTextField generoField;
    private JTextField anyoField;

    private JMenu ventanaAlquileres;

    private JMenuItem nuevoAlquiler;
    private JTextField dnFieldAlquilar;
    private JTextField idPeliculaAlquilar;

    private JMenuItem devolverAlquiler;
    private JTextField dnFieldDevolver;
    private JTextField idPeliculaDevolver;

    private JMenuItem verAlquiler;

    private JLabel estado;

    /*
     * PARTE 3: Frontend — Interfaz Swing (Main.java) — 35 puntos
     * Crea la clase Main que extiende JFrame. Esta clase no debe contener ninguna
     * cadena SQL ni ninguna referencia a Connection, Statement, PreparedStatement o
     * ResultSet. Toda operación con datos se realiza a través del objeto bd.
     * 
     * Componentes Swing requeridos en la ventana:
     * JMenuBar con dos menús:
     * "Películas": ítems Añadir película y Ver catálogo
     * "Alquileres": ítems Nuevo alquiler, Devolver y Ver alquileres
     * JTable central con DefaultTableModel y columnas: ID · Título · Género · Año ·
     * Estado
     * JScrollPane que envuelve la JTable
     * JLabel en la zona SOUTH del BorderLayout como barra de estado
     */

    /// 1. Constructor Main() — 8 puntos
    public Main() {
        videoclub = new VideoclubBD();
        configurarVentana();
        iniciarComponentes();
        eventos();
    }

    private void configurarVentana() {
        setTitle("Videoclub");
        setLayout(new BorderLayout());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void iniciarComponentes() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        /// Menu
        menu = new JMenuBar();

        ventanaPeliculas = new JMenu("Peliculas");
        verCatalogo = new JMenuItem("Catalogo");
        agregarPelicula = new JMenuItem("Añadir Pelicula");
        ventanaPeliculas.add(verCatalogo);
        ventanaPeliculas.add(agregarPelicula);

        ventanaAlquileres = new JMenu("Alquileres");
        nuevoAlquiler = new JMenuItem("Nuevo Alquiler");
        devolverAlquiler = new JMenuItem("Devolver Pelicula");
        verAlquiler = new JMenuItem("Ver Alquileres");
        ventanaAlquileres.add(nuevoAlquiler);
        ventanaAlquileres.add(devolverAlquiler);
        ventanaAlquileres.add(verAlquiler);

        menu.add(ventanaPeliculas);
        menu.add(ventanaAlquileres);

        setJMenuBar(menu);

        /// peliculas

        /// /panel catalogo
        ///
        JTable tablaResultados = new JTable(new DefaultTableModel());
        JScrollPane panelCentral = new JScrollPane(tablaResultados);

        /// /ventana dialogo añadir pelicula
        

        /// alquileres
        /// /panel alquileres
        /// /ventana dialogo añadir alquiler
        

        /// /ventana dialogo devolver alquiler
        

        /// Estados
        estado = new JLabel("");
        /// organizar paneles

        mainPanel.add(panelCentral, BorderLayout.CENTER);
        mainPanel.add(estado, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void eventos() {
        agregarPelicula.addActionListener(e -> accionAnyadirPelicula());

        nuevoAlquiler.addActionListener(e -> accionNuevoAlquiler());

        devolverAlquiler.addActionListener(e -> accionDevolver());

        verAlquiler.addActionListener(e -> accionVerAlquileres());

        verCatalogo.addActionListener(e -> verCatalogo());
    }

    /// 2. Método actualizarTabla() — 4 puntos
    public void actualizarTabla() {
    }

    /// 3. Método accionAnyadirPelicula() — 5 puntos
    private void accionAnyadirPelicula() {
        JDialog dialog = new JDialog(this, "Nuevo Alquiler");
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(2, 6, 10, 10));


        dialog.add(new JLabel("Titulo:"));
        tituloField = new JTextField();
        dialog.add(tituloField);
        dialog.add(new JLabel("Genero:"));
        generoField = new JTextField();
        dialog.add(generoField);
        dialog.add(new JLabel("Año:"));
        anyoField = new JTextField();
        dialog.add(anyoField);
        dialog.add(new JLabel(""));
        dialog.add(new JLabel(""));
        dialog.add(new JLabel(""));
        dialog.add(new JLabel(""));
        dialog.add(new JLabel(""));
        JButton agregar = new JButton("Guardar");
        dialog.add(agregar);
        dialog.setVisible(true);
    }

    /// 4. Método accionNuevoAlquiler() — 8 puntos
    private void accionNuevoAlquiler() {
        JDialog dialog = new JDialog(this, "Nuevo Alquiler");
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(1, 5, 10, 10));

        
        dialog.add(new JLabel("DNI:"));
        dnFieldAlquilar = new JTextField();
        dialog.add(dnFieldAlquilar);
        nuevoAlquiler.add(new JLabel("ID Pelicula:"));
        idPeliculaAlquilar = new JTextField();
        dialog.add(idPeliculaAlquilar);
        JButton agregar = new JButton("Guardar");
        dialog.add(agregar);
        dialog.setVisible(true);
    }
    /// ⚠️ Para mostrar el título en la barra de estado puedes buscarlo en los datos
    /// de obtenerPeliculas() o usar una consulta adicional en el backend.

    /// 5. Método accionDevolver() — 5 puntos
    private void accionDevolver() {
        JDialog dialog = new JDialog(this, "Devolver");
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(1, 5, 10, 10));
        
        dialog.add(new JLabel("DNI:"));
        dnFieldDevolver = new JTextField();
        dialog.add(dnFieldDevolver);
        dialog.add(new JLabel("ID Pelicula:"));
        idPeliculaDevolver = new JTextField();
        dialog.add(idPeliculaDevolver);
        JButton agregar = new JButton("Guardar");
        dialog.add(agregar);
        dialog.setVisible(true);
    }

    /// 6. Método accionVerAlquileres() — 3 puntos
    private void accionVerAlquileres() {
    }

    /// 7. Método verCatalogo() — 2 puntos (llamado desde el ítem "Ver catálogo")
    private void verCatalogo() {
    }

    /// 8. Método main
    public static void main(String[] args) {
    }

}