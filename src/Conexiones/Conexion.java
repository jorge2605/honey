package Conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {

    public Connection getConexion() throws SQLException{
        String url = "jdbc:sqlserver://localhost:1433;"
                + "databaseName=master;"
                + "user=jorge;"
                + "password=123456789Aa.;"
                + "encrypt=false";

        return DriverManager.getConnection(url);
    }
}
