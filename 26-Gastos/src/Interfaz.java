import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.*;

public class Interfaz extends javax.swing.JFrame {
    private Gastos gastos;
    private JTextField nombreField;
    private JTextField cantidadField;
    private JTextField fechaField;
    private JComboBox<String> categoriaCombo;
    private JTextArea listaDeGastos;
    private JLabel statusLabel;

    public Interfaz() {
        gastos = new Gastos();
        configurarVentana();
        inicializarComponentes();
        actualizarInterfaz();
    }

    public void configurarVentana() {
        setTitle("Gestor de Gastos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        nombreField = new JTextField();
        cantidadField = new JTextField();
        categoriaCombo = new JComboBox<>(new String[] { "A", "B", "Otros" });
        JButton agregarBtn = new JButton("Agregar");
        inputPanel.add(new JLabel("Nombre:"));
        inputPanel.add(nombreField);
        inputPanel.add(new JLabel("Cantidad:"));
        inputPanel.add(cantidadField);
        inputPanel.add(new JLabel("Fecha:"));
        inputPanel.add(fechaField);
        inputPanel.add(new JLabel("Categoria:"));
        inputPanel.add(categoriaCombo);
        inputPanel.add(new JLabel(""));
        inputPanel.add(agregarBtn);
        listaDeGastos = new JTextArea();
        listaDeGastos.setEditable(false);
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(listaDeGastos), BorderLayout.CENTER);
        add(mainPanel);

    }

    public void actualizarInterfaz() {

    }
}
