import javax.swing.*;
import java.awt.*;

public class Interfaz extends JFrame {

    public Interfaz() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle("Interfaz1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes() {
        JMenuBar menu = new JMenuBar();
        JMenu pestana1 = new JMenu("Opc1");
        JMenu pestana2 = new JMenu("Opc2");
        JMenuItem p11 = new JMenuItem("p11");
        JMenuItem p22 = new JMenuItem("p22");
        JLabel titulo1 = new JLabel("Titulo1");
        JLabel titulo2 = new JLabel("Titulo2");
        TextField campo1 = new TextField("");
        JButton boton = new JButton();
        TextArea resultado = new TextArea();

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel barraSup = new JPanel(new GridLayout(1, 2, 2, 1));
        pestana1.add(p11);
        pestana2.add(p22);
        menu.add(pestana1);
        menu.add(pestana2);
        barraSup.add(menu);
        mainPanel.add(barraSup, BorderLayout.NORTH);

        JPanel areaAbajo = new JPanel(new GridLayout(1, 1, 10, 9));
        JTabbedPane hojas = new JTabbedPane();
        hojas.addTab("1", null);
        hojas.addTab("2", null);
        areaAbajo.add(hojas);
        mainPanel.add(areaAbajo);

        add(mainPanel);
    }

}