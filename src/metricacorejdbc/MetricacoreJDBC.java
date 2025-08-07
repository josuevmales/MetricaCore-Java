

package metricacorejdbc;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MetricacoreJDBC {

    // Datos de conexión
    static final String URL = "jdbc:mysql://localhost:3306/metricore";
    static final String USER = "root";
    static final String PASSWORD = "males1995";

    public static void main(String[] args) {
        try {
            // Cargar el controlador JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Controlador JDBC cargado correctamente.");

            
            
            // Conectar con la base de datos
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos.");

            // Ejecutar las funciones
            insertarUsuario(conexion);
            consultarUsuarios(conexion);
            actualizarUsuario(conexion, 1, "Carlos Torres Modificado", "nuevo@email.com");
            eliminarUsuario(conexion, 2); // Por ejemplo, eliminar el usuario con ID 2

            // Cerrar conexión
            conexion.close();
            System.out.println("Conexión cerrada.");

        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(MetricacoreJDBC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // *Método para insertar un usuario
    public static void insertarUsuario(Connection conexion) throws SQLException {
        String insertQuery = "INSERT INTO usuarios(nombre_usuario, correo, contraseña, rol) " +
                             "VALUES ('Ximenita Vega', 'liana@cliente.com', 'password456', 'cliente')";
        Statement stmt = conexion.createStatement();
        stmt.executeUpdate(insertQuery);
        System.out.println("Usuario insertado correctamente.");
        stmt.close();
    }

    // *Método para consultar todos los usuarios
    public static void consultarUsuarios(Connection conexion) throws SQLException {
        String selectQuery = "SELECT * FROM usuarios";
        Statement stmt = conexion.createStatement();
        ResultSet rs = stmt.executeQuery(selectQuery);
        System.out.println("Lista de usuarios:");

        while (rs.next()) {
            int id = rs.getInt("id_usuario");
            String nombre = rs.getString("nombre_usuario");
            String correo = rs.getString("correo");
            String rol = rs.getString("rol");
            boolean estado = rs.getBoolean("estado");
            Timestamp fecha = rs.getTimestamp("fecha_creacion");

            System.out.println("ID: " + id + " | Nombre: " + nombre + " | Correo: " + correo +
                               " | Rol: " + rol + " | Estado: " + estado + " | Fecha: " + fecha);
        }

        rs.close();
        stmt.close();
    }

    // *Método para actualizar un usuario
    public static void actualizarUsuario(Connection conexion, int idUsuario, String nuevoNombre, String nuevoCorreo) throws SQLException {
        String updateQuery = "UPDATE usuarios SET nombre_usuario = ?, correo = ? WHERE id_usuario = ?";
        PreparedStatement pstmt = conexion.prepareStatement(updateQuery);
        pstmt.setString(1, nuevoNombre);
        pstmt.setString(2, nuevoCorreo);
        pstmt.setInt(3, idUsuario);

        int filasActualizadas = pstmt.executeUpdate();
        if (filasActualizadas > 0) {
            System.out.println("Usuario actualizado correctamente.");
        } else {
            System.out.println("No se encontró el usuario con ID: " + idUsuario);
        }

        pstmt.close();
    }

    // *Método para eliminar un usuario
    public static void eliminarUsuario(Connection conexion, int idUsuario) throws SQLException {
        String deleteQuery = "DELETE FROM usuarios WHERE id_usuario = ?";
        PreparedStatement pstmt = conexion.prepareStatement(deleteQuery);
        pstmt.setInt(1, idUsuario);

        int filasEliminadas = pstmt.executeUpdate();
        if (filasEliminadas > 0) {
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("No se encontró el usuario con ID: " + idUsuario);
        }

        pstmt.close();
    }
}
