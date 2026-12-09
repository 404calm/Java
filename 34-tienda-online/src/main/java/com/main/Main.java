package com.main;

import com.view.VistaPrincipal;
import com.controller.TiendaController;
import com.model.Productos;
import com.model.Clientes;
import com.model.Pedidos;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            VistaPrincipal vista = new VistaPrincipal();

            Productos productosDao = new Productos();
            Clientes clientesDao = new Clientes();
            Pedidos pedidosDao = new Pedidos();

            new TiendaController(vista, productosDao, clientesDao, pedidosDao);

            vista.setVisible(true);
        });
    }
}