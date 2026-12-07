package vallegrande.edu.pe.demo;

import vallegrande.edu.pe.demo.model.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Clase temporal para comprobar que la conexión al RDS funciona.
 * Ejecutar con la flecha verde junto al main.
 */
public class PruebaConexion {

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM reparacion")) {

            rs.next();
            System.out.println("Conexion exitosa. Registros en reparacion: " + rs.getInt(1));

        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
    }
}