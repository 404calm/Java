package com.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Pedidos {

    public List<Pedido> listarPedidos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos";

        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("ID_Cliente"));

                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("ID_Pedido"));
                p.setCliente(cliente);
                p.setFecha(rs.getDate("Fecha_Pedido"));
                p.setEstado(rs.getString("Estado"));
                p.setTotal(rs.getDouble("Total"));

                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar pedidos: " + e.getMessage());
        }

        return lista;
    }

    public void crearPedido(Pedido pedido) {
        String sqlPedido = "INSERT INTO pedidos (ID_Cliente, Fecha_Pedido, Estado, Total) VALUES (?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalles_pedido (ID_Pedido, ID_Producto, Cantidad, Precio_Unit, Subtotal) VALUES (?, ?, ?, ?, ?)";
        String sqlStock = "UPDATE productos SET Stock = Stock - ? WHERE ID_Producto = ?";

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false);

            try (PreparedStatement psPedido = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {

                psPedido.setInt(1, pedido.getCliente().getIdCliente());
                psPedido.setDate(2, new java.sql.Date(pedido.getFecha().getTime()));
                psPedido.setString(3, pedido.getEstado());
                psPedido.setDouble(4, pedido.getTotal());

                psPedido.executeUpdate();

                ResultSet rs = psPedido.getGeneratedKeys();

                int idPedidoGenerado = 0;

                if (rs.next()) {
                    idPedidoGenerado = rs.getInt(1);
                }

                try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle);
                        PreparedStatement psStock = con.prepareStatement(sqlStock)) {

                    for (DetallePedido d : pedido.getDetalles()) {
                        psDetalle.setInt(1, idPedidoGenerado);
                        psDetalle.setInt(2, d.getProducto().getIdProd());
                        psDetalle.setInt(3, d.getCantidad());
                        psDetalle.setDouble(4, d.getPrecioUnitario());
                        psDetalle.setDouble(5, d.getSubtotal());
                        psDetalle.executeUpdate();

                        psStock.setInt(1, d.getCantidad());
                        psStock.setInt(2, d.getProducto().getIdProd());
                        psStock.executeUpdate();
                    }
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                System.err.println("Error al crear pedido: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}