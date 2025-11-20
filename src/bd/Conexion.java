package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de conexión a la base de datos registro_videojuegos
 * Autor: Catherine Godoy
 */
public class Conexion {
    
    public Connection obtenerConexion() {
        
        Connection conexion = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Ponemos el controlador JDBC
            
            // Nos conectamos a la BD registro_videojuegos
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/registro_videojuegos", 
                "root", 
                ""
            );
            
            System.out.println("Conexion exitosa a registro_videojuegos");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
        }
        
        return conexion;
    }
}