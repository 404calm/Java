package com.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class VistaPrincipal extends JFrame {
    
    private JTabbedPane pestanas;
    private DefaultTableModel modeloTablaProductos;

    // Componentes del Módulo de Productos (requisito 2.1)
    private JPanel panelProductos;
    private JTable tablaProductos;
    private JButton btnCargarProductos;
    private JTextField txtBuscarProducto;

    // Componentes del Módulo de Clientes (requisito 2.2)
    private JPanel panelClientes;
    private JComboBox<String> comboClientesPedido;
    private DefaultTableModel modeloTablaClientes;
    private JTable tablaClientes;
    private JButton btnCargarClientes;
    private JButton btnNuevoCliente;
    private JButton btnEditarCliente;
    private JButton btnEliminarCliente;

    // Componentes del Módulo de Pedidos (requisito 2.3)
    private JPanel panelPedidos;
    private JTable tablaCarrito;
    private DefaultTableModel modeloTablaCarrito;
    private JButton btnAgregarAlCarrito;
    private JButton btnConfirmarPedido;
    private JLabel lblTotalPedido;

    public VistaPrincipal() {
        // Configuración de la ventana principal
        setTitle("Gestión de Tienda Online - Ecommerce");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana

        // Componentes
        pestanas = new JTabbedPane();

        // Pestañas/módulos
        initModuloProductos();
        initModuloClientes();
        initModuloPedidos();

        // +Pestañas
        add(pestanas);
    }

    // PRODUCTOS
    private void initModuloProductos() {
        panelProductos = new JPanel(new BorderLayout());

        // Columnas
        String[] columnas = { "ID", "Nombre", "Descripción", "Precio", "Stock" };
        modeloTablaProductos = new DefaultTableModel(columnas, 0);

        tablaProductos = new JTable(modeloTablaProductos);
        JScrollPane scrollTabla = new JScrollPane(tablaProductos); // Se la pasamos al scroll

        // Filtros
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscarProducto = new JTextField(20);
        btnCargarProductos = new JButton("Buscar/Filtrar");
        panelFiltros.add(new JLabel("Buscar: "));
        panelFiltros.add(txtBuscarProducto);
        panelFiltros.add(btnCargarProductos);

        // Productos
        panelProductos.add(panelFiltros, BorderLayout.NORTH);
        panelProductos.add(scrollTabla, BorderLayout.CENTER); // Agregamos el scroll que contiene a la tabla real

        // +Pestañas
        pestanas.addTab("Productos", panelProductos);

    }

    // METODOS PROD.
    public JButton getBtnCargarProductos() {
        return btnCargarProductos;
    }

    public String getTextoBusquedaProducto() {
        return txtBuscarProducto.getText();
    }

    public DefaultTableModel getModeloTablaProductos() {
        return modeloTablaProductos;
    }

    public JTable getTablaProductos() {
        return tablaProductos;
    }

    // CLIENTES
    private void initModuloClientes() {
        panelClientes = new JPanel(new BorderLayout());

        String[] columnas = { "ID", "Nombre", "Email", "Teléfono", "Dirección" };
        modeloTablaClientes = new DefaultTableModel(columnas, 0);
        tablaClientes = new JTable(modeloTablaClientes);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnCargarClientes = new JButton("Cargar clientes");
        btnNuevoCliente = new JButton("Nuevo");
        btnEditarCliente = new JButton("Editar");
        btnEliminarCliente = new JButton("Eliminar");

        panelBotones.add(btnCargarClientes);
        panelBotones.add(btnNuevoCliente);
        panelBotones.add(btnEditarCliente);
        panelBotones.add(btnEliminarCliente);

        panelClientes.add(panelBotones, BorderLayout.NORTH);
        panelClientes.add(new JScrollPane(tablaClientes), BorderLayout.CENTER);

        pestanas.addTab("Clientes", panelClientes);
    }

    // METODOS CLIENT
    public JComboBox<String> getComboClientesPedido() {
        return comboClientesPedido;
    }

    public DefaultTableModel getModeloTablaClientes() {
        return modeloTablaClientes;
    }

    public JButton getBtnCargarClientes() {
        return btnCargarClientes;
    }

    public JButton getBtnNuevoCliente() {
        return btnNuevoCliente;
    }

    public JButton getBtnEditarCliente() {
        return btnEditarCliente;
    }

    public JButton getBtnEliminarCliente() {
        return btnEliminarCliente;
    }

    public JTable getTablaClientes() {
        return tablaClientes;
    }

    // PEDIDOS
    private void initModuloPedidos() {
        panelPedidos = new JPanel(new BorderLayout());

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));

        comboClientesPedido = new JComboBox<>();
        btnAgregarAlCarrito = new JButton("Agregar producto seleccionado al carrito");
        btnConfirmarPedido = new JButton("Confirmar pedido");

        panelSuperior.add(new JLabel("Cliente:"));
        panelSuperior.add(comboClientesPedido);
        panelSuperior.add(btnAgregarAlCarrito);
        panelSuperior.add(btnConfirmarPedido);

        String[] columnas = { "ID Producto", "Nombre", "Cantidad", "Precio Unitario", "Subtotal" };
        modeloTablaCarrito = new DefaultTableModel(columnas, 0);
        tablaCarrito = new JTable(modeloTablaCarrito);

        lblTotalPedido = new JLabel("Total: $0.00");

        panelPedidos.add(panelSuperior, BorderLayout.NORTH);
        panelPedidos.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);
        panelPedidos.add(lblTotalPedido, BorderLayout.SOUTH);

        pestanas.addTab("Pedidos", panelPedidos);
    }

    // MÉTODOS PEDIDOS
    public JButton getBtnAgregarAlCarrito() {
        return btnAgregarAlCarrito;
    }

    public JButton getBtnConfirmarPedido() {
        return btnConfirmarPedido;
    }

    public DefaultTableModel getModeloTablaCarrito() {
        return modeloTablaCarrito;
    }

    public void setTextoTotalPedido(String texto) {
        lblTotalPedido.setText(texto);
    }

}
