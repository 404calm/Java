package com.ex1universidad;

import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class GestorDatos {

    Scanner sc = new Scanner(System.in);

    private static String ultimaMatricula;
    public GestorDatos (){
        String sqlStr = "SELECT MAX(matricula) AS maxMatricula FROM estudiantes";
        ultimaMatricula = "A1111111";
        try (Connection con = openConnection();
            PreparedStatement ps = con.prepareStatement(sqlStr);){
                ResultSet rs = ps.executeQuery();
                if(rs.next())
                    ultimaMatricula = rs.getString("maxMatricula"); 
                    
            } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public static String siguienteMatricula(){
        int numeroMatricula;
        String numeroString;
        numeroString = ultimaMatricula.substring(1);
        numeroMatricula = Integer.valueOf(numeroString);
        numeroMatricula +=1;
        ultimaMatricula = "A" + numeroMatricula;
        return ultimaMatricula;
    }

    public void addEstudiante(String matricula, String nombre, String apellido, String email, Date fecha_nac, String telefono,
            int activo) {
        String sqlStr = "INSERT INTO estudiantes (matricula, nombre, apellidos, email, fecha_nac, telefono, activo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = openConnection();
            PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, matricula);
            ps.setString(2, nombre);
            ps.setString(3, apellido);
            ps.setString(4, email);
            ps.setDate(5, fecha_nac);
            ps.setString(6, telefono);
            ps.setInt(7, activo);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public void registrarCalificacion(int estudiante_id, int curso_id, double parcial1, double parcial2, double parcial3, double final_exam) {
        String sqlStr = "INSERT INTO matriculas (estudiante_id, curso_id, parcial1, parcial2, parcial3, final_exam) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setInt(1, estudiante_id);
            ps.setInt(2, curso_id);
            ps.setDouble(3, parcial1);
            ps.setDouble(4, parcial2);
            ps.setDouble(5, parcial3);
            ps.setDouble(6, final_exam);
            ps.executeUpdate();

            } catch (Exception e) {
            // TODO: handle exception
        }
    }

    // MEJOR 1 por variable a cambiar
    public void updateEstudiante(String matricula) {
        String sqlStr = "SELECT * FROM estudiantes WHERE (matricula= ?)";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, matricula);
            ResultSet updatePending = ps.executeQuery();
            if (updatePending != null) {
                String nombre = null;
                String apellido = null;
                String email = null;
                String telefono = null;
                LocalDate fecha_nac = null;
                while (updatePending.next()) {
                    nombre = updatePending.getString("nombre");
                    apellido = updatePending.getString("apellidos");
                    email = updatePending.getString("email");
                    fecha_nac = updatePending.getDate("fecha_nac").toLocalDate();
                    telefono = updatePending.getString("telefono");
                }
                System.out.println("Que campo deseas modificar?:");
                System.out.println("1. Nombre");
                System.out.println("2. Apellido");
                System.out.println("3. Email");
                System.out.println("4. Fecha_nac");
                System.out.println("5. Telefono");
                System.out.println("0. Salir");
                int opc = -1;
                sc.nextInt();
                switch (opc) {
                    case 1:// nombre
                        System.out.println("Ingresa el nuevo nombre: ");
                        nombre = sc.nextLine();
                        break;
                    case 2:// apellido
                        System.out.println("Ingresa el nuevo apellido: ");
                        apellido = sc.nextLine();
                        break;
                    case 3:// email
                        System.out.println("Ingresa el nuevo email: ");
                        email = sc.nextLine();
                        break;
                    
                    /*case 4://fecha_nac
                        System.out.println("Ingresa el nuevo fecha de nacimiento: EN PROD.");
                        fecha_nac = sc.nextLine();
                        break;*/
                     
                    case 5:// telefono
                        System.out.println("Ingresa el nuevo telefono: ");
                        telefono = sc.nextLine();
                        break;
                    case 0:
                        System.out.print("EXIT");
                        break;
                    default:
                        break;
                }
                String sqlStr2 = "UPDATE FROM estudiantes SET (nombre=?, apellidos=?, email=?, telefono=?) WHERE (matricula= ?)";
                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setString(3, email);
                /* ps.setDate(4, fecha_nac); */
                ps.setString(4, telefono);// 5
                ps.executeUpdate(sqlStr2);
            } else
                System.out.println("No se ha encontrado la matricula");

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
    // NUNCA SE BORRA EN TODO CASO PASAR VALOR A INACTIVO
    /*
     * public void deleteEmpleado(String nombre, String apellido) {
     * String sqlStr = "DELETE FROM empleados WHERE nombre=? AND apellido=?";
     * try (Connection con = openConnection();
     * PreparedStatement ps = con.prepareStatement(sqlStr);) {
     * ps.setString(1, nombre);
     * ps.setString(2, apellido);
     * 
     * ps.executeUpdate();
     * } catch (Exception e) {
     * // TODO: handle exception
     * }
     * }
     */

    public void historialEstudiante(String matricula) {
        String sqlStr = "SELECT * FROM estudiantes WHERE (matricula =?)";// OR (matricula = ?)
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, matricula);
            ResultSet printHistorial = ps.executeQuery();
            while (printHistorial.next()) {
                System.out.print(printHistorial.findColumn("matricula"));
                System.out.print(printHistorial.findColumn("nombre"));
                System.out.print(printHistorial.findColumn("apellidos"));
                System.out.print(printHistorial.findColumn("email"));
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static Connection openConnection() {
        Connection con = null;
        try {

            // jdbc:mariadb://servidor:puerto/nombreBaseDatos?usuario=xxx&contraseña=xxx
            String connectionUrl = "jdbc:mariadb://localhost:3306/universidad?user=root&password=Maria.2022";

            // Obtenemos el objeto Connection que representa la conexión
            con = DriverManager.getConnection(connectionUrl);

        } catch (SQLException e) {
            // Capturamos errores relacionados con SQL y la base de datos
            System.out.println("Excepción SQL: " + e.getMessage());
        }
        return con;
    }
}
