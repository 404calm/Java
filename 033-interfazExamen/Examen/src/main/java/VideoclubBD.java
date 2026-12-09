import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideoclubBD {

    public VideoclubBD(){
        openConnection();
    }

    /// 1. Método conectarBD() — 8 puntos
    public void conectarBD() throws SQLException {
        openConnection();
    }

    public static Connection openConnection() {
        Connection con = null;
        try {
            // jdbc:mariadb://servidor:puerto/nombreBaseDatos?usuario=xxx&contraseña=xxx
            String connectionUrl = "jdbc:mariadb://localhost:3306/videoclub?user=root&password=Maria.2022";

            // Obtenemos el objeto Connection que representa la conexión
            con = DriverManager.getConnection(connectionUrl);

        } catch (SQLException e) {
            // Capturamos errores relacionados con SQL y la base de datos
            System.out.println("Excepción SQL: " + e.getMessage());
        }
        return con;
    }

    /// 2. Método cerrarConexion() — 2 puntos
    public void cerrarConexion() {
        Connection con = null;
        try {
            // jdbc:mariadb://servidor:puerto/nombreBaseDatos?usuario=xxx&contraseña=xxx
            String connectionUrl = "jdbc:mariadb://localhost:3306/videoclub?user=root&password=Maria.2022";

            // Obtenemos el objeto Connection que representa la conexión
            con = DriverManager.getConnection(connectionUrl);
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            // Capturamos errores relacionados con SQL y la base de datos
            e.printStackTrace();
            ;
        }
    }

    /// 3. Método anyadirPelicula(String titulo, String genero, int anyo) — 8 puntos
    public void anyadirPelicula(String titulo, String genero, int anyo) throws SQLException {
        String sqlStr = "INSERT INTO peliculas (titulo, genero, anyo) VALUES (?, ?, ?)";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, titulo);
            ps.setString(2, genero);
            ps.setDouble(3, anyo);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    /// 4. Método obtenerPeliculas() — 10 puntos
    public Object[][] obtenerPeliculas() throws SQLException {
        return null;
    }

    /// 5. Método registrarAlquiler(String cliente, String dni, int idPelicula, int
    /// dias) — 5 puntos
    public void registrarAlquiler(String cliente, String dni, int idPelicula, int dias) throws SQLException {
        String sqlStr = "INSERT INTO alquilerees (cliente, dni, id_pelicula, dias) VALUES (?, ?, ?, ?)";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setString(1, cliente);
            ps.setString(2, dni);
            ps.setInt(3, idPelicula);
            ps.setInt(4, dias);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }


    /// 6. Método devolverPelicula(int idPelicula) — 2 puntos
    public void devolverPelicula(int idPelicula) throws SQLException {
        String sqlStr = "DELETE FROM alquileres WHERE id_pelicula=?";
        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sqlStr);) {
            ps.setInt(1, idPelicula);

            ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    /*
     * PARTE 2: Backend — Lógica de Negocio (VideoclubBD.java) — 15 puntos
     * Añade a VideoclubBD los siguientes métodos de lógica de negocio. Pueden ser
     * private si solo los usa la propia clase, o public si los llama Main
     * directamente.
     */
    /// 1. Método siguienteId(String tabla) — 3 puntos
    private int siguienteId(String tabla) throws SQLException {
        String sql = "SELECT MAX(id) AS maximo FROM " + tabla;

        try (Connection con = openConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("maximo") + 1;
            }

            return 1;
        }
    }
    /// ⚠️ Este método se usa internamente desde anyadirPelicula() y
    /// registrarAlquiler() para asignar IDs sin necesidad de listas en memoria.

    /// 2. Método estaDisponible(int idPelicula) — 3 puntos
    public boolean estaDisponible(int idPelicula) throws SQLException {

        return true;
    }

    /// 3. Método calcularCoste(int idPelicula, int dias) — 5 puntos
    public double calcularCoste(int idPelicula, int dias) throws SQLException {
        return 0.0;
    }

    /// 4. Método obtenerAlquileres() — 4 puntos
    public Object[][] obtenerAlquileres() throws SQLException {
        String query = "SELECT * FROM alquileres";
        try {
            Statement stmt = openConnection().createStatement();
            ResultSet rs = stmt.executeQuery(query);
            ResultSetMetaData metaData = rs.getMetaData();

            int columnCount = metaData.getColumnCount();

            // Obtener nombres de columnas
            String[] columnNames = new String[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = metaData.getColumnName(i);
            }

            // Obtener datos
            List<Object[]> rows = new ArrayList<>();
            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                rows.add(row);
            }

            // Convertir List a array bidimensional
            Object[][] data = new Object[rows.size()][columnCount];
            for (int i = 0; i < rows.size(); i++) {
                data[i] = rows.get(i);
            }

            rs.close();
            stmt.close();
            return data;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}