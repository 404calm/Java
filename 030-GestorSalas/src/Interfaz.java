/*Interfaz gráfica — 20 puntos

Funcionalidades mínimas
Registrar salas.
Crear reservas.
Validar solapamientos.
Consultar reservas existentes.
Cancelar reservas.
Guardar y cargar datos entre ejecuciones. */

import javax.swing.*;
import java.awt.*;

public class Interfaz extends JFrame{
    private GestorDeSalas gestor;

    private JTextField nombreField;
    private JTextField capacidadField;
    private JTextField tipoField;
    private JButton guardaSala;

    private JTextField idReservar;
    private JTextField usuarioField;
    private JTextField horaInicioField;
    private JTextField horaFinField;
    private JButton guardarReserva;

    private JTextField fechaInformTextField;
    private JButton consultar;

    public Interfaz(){
        gestor = new GestorDeSalas();
        ventana();
        componentes();


    }

    private void ventana() {
        setTitle("Gestor de Reserva de Salas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void componentes(){
        JTabbedPane mainPanel = new JTabbedPane();
        

        //Organizar
        mainPanel.addTab("SALAS", tabSalas());
        mainPanel.addTab("RESERVAR", tabReservas());
        mainPanel.addTab("CALENDARIO", tabCalendario());
        mainPanel.addTab("RESUMEN", tabResumen());

        add(mainPanel);
        

    }
    private JPanel tabSalas(){
        // Panel de gestión de salas
        JPanel tabContent = new JPanel(new BorderLayout(10,10));
        tabContent.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JPanel top = new JPanel(new GridLayout(10,10));
        top.setBorder(BorderFactory.createTitledBorder("Crear Sala"));
        top.add(new JLabel("nombre"));
        nombreField = new JTextField();
        top.add(nombreField);
    
        top.add(new JLabel("tipo"));
        tipoField = new JTextField();
        top.add(tipoField);

        top.add(new JLabel("capacidad"));
        capacidadField = new JTextField();
        top.add(capacidadField);
        
        guardaSala = new JButton("guardar");
        top.add(guardaSala);

        tabContent.add(top, BorderLayout.NORTH);

        return tabContent;
    }
    private JPanel tabReservas(){
        // Panel para crear reservas.
        JPanel tabContent = new JPanel(new BorderLayout(10,10));
        tabContent.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JPanel top = new JPanel(new GridLayout(10,10));
        top.setBorder(BorderFactory.createTitledBorder("Crear Sala"));
        top.add(new JLabel("ID SALA"));
        idReservar = new JTextField();
        top.add(idReservar);
    
        top.add(new JLabel("FECHA/HORA INICIO"));
        horaInicioField = new JTextField();
        top.add(horaInicioField);

        top.add(new JLabel("FECHA/HORA FIN"));
        horaFinField = new JTextField();
        top.add(horaFinField);
        
        guardarReserva = new JButton("guardar");
        top.add(guardarReserva);

        tabContent.add(top, BorderLayout.NORTH);

        return tabContent;
    }

    private JPanel tabCalendario(){
        // Vista de calendario/listado de reservas.
        JPanel tabContent = new JPanel(new BorderLayout(10,10));
        tabContent.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JPanel top = new JPanel(new GridLayout(10,10));
        top.setBorder(BorderFactory.createTitledBorder("Crear Sala"));
        top.add(new JLabel("nombre"));
        nombreField = new JTextField();
        top.add(nombreField);
    
        top.add(new JLabel("tipo"));
        tipoField = new JTextField();
        top.add(tipoField);

        top.add(new JLabel("capacidad"));
        capacidadField = new JTextField();
        top.add(capacidadField);
        
        guardaSala = new JButton("guardar");
        top.add(guardaSala);

        tabContent.add(top, BorderLayout.NORTH);

        return tabContent;
    }

    private JPanel tabResumen(){
        JPanel tabContent = new JPanel(new BorderLayout(10,10));
        tabContent.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JPanel top = new JPanel(new GridLayout(10,10));
        top.setBorder(BorderFactory.createTitledBorder("Crear Sala"));
        top.add(new JLabel("nombre"));
        nombreField = new JTextField();
        top.add(nombreField);
    
        top.add(new JLabel("tipo"));
        tipoField = new JTextField();
        top.add(tipoField);

        top.add(new JLabel("capacidad"));
        capacidadField = new JTextField();
        top.add(capacidadField);
        
        guardaSala = new JButton("guardar");
        top.add(guardaSala);

        tabContent.add(top, BorderLayout.NORTH);

        return tabContent;
    }


    
    
}
