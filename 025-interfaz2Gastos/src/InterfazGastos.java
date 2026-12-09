/*Interfaz grafica swing con ventana principla menu de opciones
formulario para nuevos gastos
panels para mostrar lista de gastos 
vista resumen simple por categorias */

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InterfazGastos extends JFrame{

    public InterfazGastos() {
        configurarVentana();
        iniciarComponentes();
    }

    public void configurarVentana(){
        setTitle("Gestor de Gastos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }


    public void iniciarComponentes(){
        //COMPONENTES
        JButton agregarGasto = new JButton();
        JLabel categoria = new JLabel("CATEGORIA");
        JLabel concepto = new JLabel("CONCEPTO");
        JLabel cantidad = new JLabel("CANTIDAD");
        JLabel fecha = new JLabel("FECHA");
        TextField inputCategoria = new TextField();
        TextField inputConcepto = new TextField();
        TextField inputCantidad = new TextField();
        TextField inputFecha = new TextField();
        TextArea resultados =  new TextArea();
        //PANELES
        JPanel mainPanel = new JPanel(new GridLayout(1,1));

        
        
        
        //PANEL IZQUIERDO
        JPanel leftPanel = new JPanel(new GridLayout(2,1));
        //PANEL IZQUIERDO SUPERIOR
        JPanel upperLeftPanel = new JPanel(new GridLayout(5,2));
        upperLeftPanel.add(categoria);
        upperLeftPanel.add(inputCategoria);
        upperLeftPanel.add(concepto);
        upperLeftPanel.add(inputConcepto);
        upperLeftPanel.add(cantidad);
        upperLeftPanel.add(inputCantidad);
        upperLeftPanel.add(fecha);
        upperLeftPanel.add(inputFecha);
        upperLeftPanel.add(agregarGasto);
        leftPanel.add(upperLeftPanel);
        //PANEL IZQUIERDO INFERIOR
        JPanel lowerLeftPanel = new JPanel();
        resultados.setEditable(false);
        JScrollPane areaResultados = new JScrollPane(resultados);
        lowerLeftPanel.add(areaResultados);
        leftPanel.add(lowerLeftPanel);

        //PANEL DERECHO
        JPanel rightPanel = new JPanel();

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    private void agregarGasto(){
        try {
            double cantidad = Double.parseDouble(inputCantidad.getText());
            String categoria = (String) inputCategoria.getSelectedItem();
            String concepto = inputConcepto.getText().trim();
            LocalDate fecha;

            // Procesar la fecha
            String fechaText = fechaField.getText().trim();
            if (fechaText.isEmpty()) {
                fecha = LocalDate.now();
            } else {
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    fecha = LocalDate.parse(fechaText, formatter);
                } catch (DateTimeParseException e) {
                    JOptionPane.showMessageDialog(this,
                            "Por favor, introduzca una fecha válida en formato dd/MM/yyyy",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            if (concepto.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor, introduzca un concepto para el gasto",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            gestor.agregarGasto(cantidad, categoria, concepto, fecha);
            actualizarInterfaz();

            // Limpiar campos
            cantidadField.setText("");
            conceptoField.setText("");
            fechaField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, introduzca una cantidad válida",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    }


    
}
