// InterfazGastos.java
import javax.swing.*;
import java.awt.*;

public class Interfaz extends JFrame {
    private GestorDatos gestor;

    private JTextField nombreField;
    private JTextField departamentoField;
    private JTextArea idAuto;
    private JButton agregar;

    private JTextField idField;
    private JButton fichar;

    private DefaultListModel modeloLista;
    private JTextField idHistoricoField;
    private JList<Fichaje> historicoLista;
    private JButton ver;

    
    ///Interfaz
    public Interfaz() {
        gestor = new GestorDatos();
        configurarVentana();
        inicializarComponentes();
    }
    /// COnfigurar ventana
    private void configurarVentana() {
        setTitle("Sistema Fichaje");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
    
    /// Inciar Componentes

    @SuppressWarnings("unused")
    private void inicializarComponentes() {
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        /// Panel de Agregar Empleados
        JPanel addEmpleados = new JPanel(new GridLayout(4,2, 10, 10));
        addEmpleados.setBorder(BorderFactory.createTitledBorder("Agregar Empleados"));
        addEmpleados.add(new JLabel("Nombre: "));
        nombreField = new JTextField();
        addEmpleados.add(nombreField);

        addEmpleados.add(new JLabel("Departamento:"));
        departamentoField = new JTextField();
        addEmpleados.add(departamentoField);
    
        addEmpleados.add(new JLabel("Id:"));
        int siguienteId = gestor.getNextId();
        idAuto = new JTextArea(""+ siguienteId);

        idAuto.setEditable(false);
        addEmpleados.add(idAuto);

        addEmpleados.add(new JLabel(""));
        agregar = new JButton("AGREGAR");
        addEmpleados.add(agregar);
        
        /// Panel de Fichajes
        JPanel fichajes = new JPanel(new GridLayout(3,2,10,10));
        fichajes.setBorder(BorderFactory.createTitledBorder("Fichajes"));
        fichajes.add(new JLabel("Id:"));
        idField = new JTextField();
        fichajes.add(idField);

        fichajes.add(new JLabel(""));
        fichar = new JButton("FICHAR");
        fichajes.add(fichar);

        
        /// Panel Ver Historico
        JPanel consultaHistorico = new JPanel(new GridLayout(1,3, 10 ,10));
        consultaHistorico.setBorder(BorderFactory.createTitledBorder("Consulta Historico"));
        consultaHistorico.add(new JLabel("Id:"));
        idHistoricoField = new JTextField();
        consultaHistorico.add(idHistoricoField);

        ver = new JButton("CONSULTAR");
        consultaHistorico.add(ver);

        /// Panel de Historico
        
        modeloLista = new DefaultListModel<>();
        historicoLista = new JList<>(modeloLista);
        JScrollPane historico = new JScrollPane(historicoLista);
        historico.setBorder(BorderFactory.createTitledBorder("Historico"));
        
        ///Organizar Paneles
        JPanel leftPanel = new JPanel(new GridLayout(2,1));
        leftPanel.add(addEmpleados);
        leftPanel.add(fichajes);

        JPanel rightPanel = new JPanel(new BorderLayout(10,10));
        rightPanel.add(consultaHistorico, BorderLayout.NORTH);
        rightPanel.add(historico, BorderLayout.CENTER);

        JPanel centralPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centralPanel.add(leftPanel);
        centralPanel.add(rightPanel);
        mainPanel.add(centralPanel, BorderLayout.CENTER);
        add(mainPanel);

        ///eventos
        fichar.addActionListener(e -> fichar());
        agregar.addActionListener(e -> agregarEmpleado());
        ver.addActionListener(e-> verHistorico());
        
    }
    ///Eventos
    private void agregarEmpleado(){
        String nombre = nombreField.getText();
        String departamento = departamentoField.getText();
        gestor.agregarEmpleado(nombre, departamento);
        int siguienteId = gestor.getNextId();
        idAuto = new JTextArea(""+ siguienteId);
    }

    private void fichar(){
        int idEmpleado = Integer.parseInt(idField.getText());
        gestor.agregarfichaje(idEmpleado);
    }

    private void verHistorico(){
        int idEmpleado = Integer.parseInt(idHistoricoField.getText());
        modeloLista.clear();
        modeloLista.addAll(gestor.verHistorico(idEmpleado));
    }
}