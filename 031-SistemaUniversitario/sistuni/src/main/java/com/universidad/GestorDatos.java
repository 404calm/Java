package com.universidad;
import java.sql.*;


public class GestorDatos {
    public void addEstudiante(String nombre, String apellido, String email, Date fecha_nac, String telefono, int activo) {
        String sqlStr = "INSERT INTO empleados (nombre, apellido, email, fecha_nac, telefono, activo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setDate(4, fecha_nac);
            ps.setString(5, telefono);
            ps.setInt(6, activo);
            
            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    //MEJOR 1 por variable a cambiar
    /*public void updateEstudiante(String nombre, String apellido, String email, Date fecha_nac, String telefono, int activo) {
        String sqlStr = "UPDATE empleados SET email=? WHERE nombre=? AND apellido=?";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setDate(4, fecha_nac);
            ps.setString(5, telefono);
            ps.setInt(6, activo);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }*/

    /*public void deleteEmpleado(String nombre, String apellido) {
        String sqlStr = "DELETE FROM empleados WHERE nombre=? AND apellido=?";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }*/

    /*public void historialEstudiante(String nombre, String apellido) {
        String sqlStr = "SELECT * FROM estudiantes WHERE (nombre =? AND apellidos= ?)";//OR (matricula = ?)
        String sqlStr = "JOIN estudiante "
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ResultSet rs = ps.executeQuery();

            System.out.printf("%30s  %30s  %30s\n\n",
                    "Nombre",
                    "Apellido",
                    "Email");
            while (rs.next()) {
                System.out.printf("%30s  %30s  %30.2f\n",
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getDouble("email"));
            }


        } catch (Exception e) {
            // TODO: handle exception
        }
    }*/

    public static Connection openConnection() {
        Connection con = null;
        try {
            
            // jdbc:mariadb://servidor:puerto/nombreBaseDatos?usuario=xxx&contraseña=xxx
            String connectionUrl = "jdbc:mariadb://localhost:3306/sistemauniv?user=root&password=Maria.2022";

            // Obtenemos el objeto Connection que representa la conexión
            con = DriverManager.getConnection(connectionUrl);

        } catch (SQLException e) {
            // Capturamos errores relacionados con SQL y la base de datos
            System.out.println("Excepción SQL: " + e.getMessage());
        }
        return con;
    }
}

