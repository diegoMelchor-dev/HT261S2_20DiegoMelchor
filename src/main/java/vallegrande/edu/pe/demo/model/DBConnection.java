package vallegrande.edu.pe.demo.model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Entrega la conexión JDBC a MySQL (AWS RDS).
 * Las credenciales NO están en el código: se leen del archivo
 * config.properties, que está en .gitignore y no se sube a GitHub.
 */
public class DBConnection {

    private static final String CONFIG_FILE = "config.properties";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(CONFIG_FILE)) {
            props.load(in);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer " + CONFIG_FILE
                    + ". Crealo en la raiz del proyecto: " + e.getMessage(), e);
        }

        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password"));
    }
}