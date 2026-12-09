import java.awt.*;
//import java.awt.event.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Interfaz extends Frame {
    TextArea nota = new TextArea();
    public Interfaz() {
        Frame frame = new Frame("NotePad");
        frame.setLayout(new GridLayout(1,1));
        
        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("Menu");
        Menu filMenu2 = new Menu("menu2");
        MenuItem newItem = new MenuItem("Nuevo");
        MenuItem openItem = new MenuItem("Abrir");
        MenuItem saveItem = new MenuItem("Guardar");
        MenuItem exitItem = new MenuItem("Salir");

        

        menuBar.add(fileMenu);
        menuBar.add(filMenu2);
        frame.setMenuBar(menuBar);
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        frame.add(nota);
        frame.setSize(300, 200);
        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                salir();
            }
        });
        
        openItem.addActionListener(e-> abrirNota());
        newItem.addActionListener(e -> nuevaNota());
        saveItem.addActionListener(e -> guardarNota());
        exitItem.addActionListener(e -> salir());
        /*fileMenu.addActionListener(null); addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                frame.dispose();
            }
        });*/

    }
    public void salir(){
        dispose();
        System.exit(0);
    }
    public void nuevaNota(){
        nota.setText("");
    }
    public void abrirNota(){
        FileDialog openWindow = new FileDialog(this, "Abrir Archivo", FileDialog.LOAD);
        openWindow.setVisible(true);
        String nombre = openWindow.getFile();
        String rutaArchivo = openWindow.getDirectory();
        try{
            BufferedReader abrirNota = new BufferedReader(new FileReader(rutaArchivo + nombre));
            nuevaNota();
            String linea;
            while ((linea = abrirNota.readLine()) != null){
                nota.append(linea + "\n");
            }
            abrirNota.close();
        } catch (Exception e){}
    }
 void guardarNota(){
        FileDialog saveWindow = new FileDialog(this, "Guardar Archivo", FileDialog.SAVE);
        saveWindow.setVisible(true);
        String nombre = saveWindow.getFile();
        String rutaArchivo = saveWindow.getDirectory();

        try {
            BufferedWriter notaGuardada = new BufferedWriter(new FileWriter(rutaArchivo + nombre));
            notaGuardada.write(nota.getText());
            notaGuardada.close();
        } catch (Exception e){
        }
    }

}
