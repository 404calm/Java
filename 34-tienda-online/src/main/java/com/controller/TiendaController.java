package com.controller;

import com.view.VistaPrincipal;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import com.model.*;
import java.util.Date;
import javax.swing.JOptionPane;

public class TiendaController {
    private VistaPrincipal vista;
    private Productos productos;
    private Clientes clientes;
    private Pedidos pedidos;

    private Pedido pedidoActual;
    private List<Cliente> listaClientes;

    public TiendaController(VistaPrincipal vista, Productos productos, Clientes clientes, Pedidos pedidos) {
        this.vista = vista;
        this.productos = productos;
        this.clientes = clientes;
        this.pedidos = pedidos;

        this.pedidoActual = new Pedido();
        this.pedidoActual.setFecha(new Date());
        this.pedidoActual.setEstado("Pendiente");

        this.vista.getBtnCargarProductos().addActionListener(e -> cargarTablaProductos());
        this.vista.getBtnAgregarAlCarrito().addActionListener(e -> agregarProductoAlCarrito());
        this.vista.getBtnConfirmarPedido().addActionListener(e -> confirmarPedido());
        this.vista.getBtnCargarClientes().addActionListener(e -> cargarTablaClientes());
        cargarClientesEnCombo();
        this.vista.getBtnNuevoCliente().addActionListener(e -> nuevoCliente());
        this.vista.getBtnEditarCliente().addActionListener(e -> editarCliente());
        this.vista.getBtnEliminarCliente().addActionListener(e -> eliminarCliente());
    }

    // PRODUCTOS
    private void cargarTablaProductos() {
        // Clean Slate de tabla
        DefaultTableModel modelo = vista.getModeloTablaProductos();
        modelo.setRowCount(0);

        // Cargamos productos
        List<Producto> lProductos = productos.listarProductos();

        // modelamos la carga de productos
        for (Producto p : lProductos) {
            Object[] fila = {
                    p.getIdProd(),
                    p.getNombre(),
                    p.getDescripcion(),
                    p.getPrecio(),
                    p.getStock()
            };
            modelo.addRow(fila);
        }
    }

    // CLIENTES
    private void cargarClientesEnCombo() {
        listaClientes = clientes.listarClientes();

        vista.getComboClientesPedido().removeAllItems();

        for (Cliente c : listaClientes) {
            vista.getComboClientesPedido().addItem(c.getNombre());
        }
    }

    private void cargarTablaClientes() {
        DefaultTableModel modelo = vista.getModeloTablaClientes();
        modelo.setRowCount(0);

        List<Cliente> lista = clientes.listarClientes();

        for (Cliente c : lista) {
            Object[] fila = {
                    c.getIdCliente(),
                    c.getNombre(),
                    c.getEmail(),
                    c.getTelefono(),
                    c.getDireccion()
            };

            modelo.addRow(fila);
        }
    }

    private void nuevoCliente() {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        String email = JOptionPane.showInputDialog("Email:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        String direccion = JOptionPane.showInputDialog("Dirección:");

        if (nombre == null || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre es obligatorio.");
            return;
        }

        Cliente c = new Cliente();
        c.setNombre(nombre);
        c.setEmail(email);
        c.setTelefono(telefono);
        c.setDireccion(direccion);

        clientes.crearCliente(c);

        cargarTablaClientes();
        cargarClientesEnCombo();

        JOptionPane.showMessageDialog(null, "Cliente creado correctamente.");
    }

    private void editarCliente() {
        int fila = vista.getTablaClientes().getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente.");
            return;
        }

        int id = Integer.parseInt(vista.getTablaClientes().getValueAt(fila, 0).toString());
        String nombreActual = vista.getTablaClientes().getValueAt(fila, 1).toString();
        String emailActual = vista.getTablaClientes().getValueAt(fila, 2).toString();
        String telefonoActual = vista.getTablaClientes().getValueAt(fila, 3).toString();
        String direccionActual = vista.getTablaClientes().getValueAt(fila, 4).toString();

        String nombre = JOptionPane.showInputDialog("Nombre:", nombreActual);
        String email = JOptionPane.showInputDialog("Email:", emailActual);
        String telefono = JOptionPane.showInputDialog("Teléfono:", telefonoActual);
        String direccion = JOptionPane.showInputDialog("Dirección:", direccionActual);

        if (nombre == null || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre es obligatorio.");
            return;
        }

        Cliente c = new Cliente();
        c.setIdCliente(id);
        c.setNombre(nombre);
        c.setEmail(email);
        c.setTelefono(telefono);
        c.setDireccion(direccion);

        clientes.actualizarCliente(c);

        cargarTablaClientes();
        cargarClientesEnCombo();

        JOptionPane.showMessageDialog(null, "Cliente actualizado correctamente.");
    }

    private void eliminarCliente() {
        int fila = vista.getTablaClientes().getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente.");
            return;
        }

        int id = Integer.parseInt(vista.getTablaClientes().getValueAt(fila, 0).toString());

        int confirmacion = JOptionPane.showConfirmDialog(
                null,
                "¿Seguro que deseas eliminar este cliente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            clientes.eliminarCliente(id);
            cargarTablaClientes();
            cargarClientesEnCombo();

            JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente.");
        }
    }

    // PEDIDOS
    private void agregarProductoAlCarrito() {
        int fila = vista.getTablaProductos().getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un producto de la tabla Productos.");
            return;
        }

        int idProducto = Integer.parseInt(vista.getTablaProductos().getValueAt(fila, 0).toString());
        String nombre = vista.getTablaProductos().getValueAt(fila, 1).toString();
        double precio = Double.parseDouble(vista.getTablaProductos().getValueAt(fila, 3).toString());

        String cantidadTexto = JOptionPane.showInputDialog("Cantidad:");

        if (cantidadTexto == null || cantidadTexto.isEmpty()) {
            return;
        }

        int cantidad = Integer.parseInt(cantidadTexto);

        Producto producto = new Producto();
        producto.setIdProd(idProducto);
        producto.setNombre(nombre);
        producto.setPrecio(precio);

        DetallePedido detalle = new DetallePedido(0, producto, cantidad, precio);

        pedidoActual.agregarDetallePedido(detalle);

        Object[] filaCarrito = {
                producto.getIdProd(),
                producto.getNombre(),
                cantidad,
                precio,
                detalle.getSubtotal()
        };

        vista.getModeloTablaCarrito().addRow(filaCarrito);
        vista.setTextoTotalPedido("Total: $" + pedidoActual.getTotal());
    }

    private void confirmarPedido() {
        int indiceCliente = vista.getComboClientesPedido().getSelectedIndex();

        if (indiceCliente == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente.");
            return;
        }

        if (pedidoActual.getDetalles().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El carrito está vacío.");
            return;
        }

        Cliente clienteSeleccionado = listaClientes.get(indiceCliente);

        pedidoActual.setCliente(clienteSeleccionado);
        pedidoActual.setFecha(new Date());
        pedidoActual.setEstado("Pendiente");
        pedidoActual.calcularTotal();

        pedidos.crearPedido(pedidoActual);

        JOptionPane.showMessageDialog(null, "Pedido creado correctamente.");

        pedidoActual = new Pedido();
        pedidoActual.setFecha(new Date());
        pedidoActual.setEstado("Pendiente");

        vista.getModeloTablaCarrito().setRowCount(0);
        vista.setTextoTotalPedido("Total: $0.00");

        cargarTablaProductos();
    }

}
