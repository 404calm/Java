package com.examples;

import java.awt.*;
import java.awt.event.MouseListener;
//import java.awt.event.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    static Credenciales nuevaCredencial;
    public static void main(String[] args) {
        Frame frame = new Frame("Formulario de Registro");
        frame.setLayout(new GridLayout(4,1));
        Button validarBtn = new Button("Validar");

        

        Label lblName = new Label("Nombre:");
        TextField nombre = new TextField();
        String nombreInput = null;

        Label lblPwd = new Label("Contraseña:");
        TextField pwd = new TextField();
        String pwdInput = null;

        Label lblEmail = new Label("Email:");
        TextField email = new TextField();
        String emailInput = null;

        


        frame.add(lblName);
        frame.add(nombre);
        frame.add(lblPwd);
        frame.add(pwd);
        frame.add(lblEmail);
        frame.add(email);
        frame.add(validarBtn);
        frame.setSize(300, 200);
        frame.setVisible(true);

        frame.addMouseListener(MouseListener 1); {
            nuevaCredencial.setNombre(nombre);
            nuevaCredencial.setPwd(pwd);
            nuevaCredencial.setEmail(email);
            
        }
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                frame.dispose();
            }
        });
    }
    /*private validacion (String nombreInput, String pwdInput, String emailInput){

    }*/
}