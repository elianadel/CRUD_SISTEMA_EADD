package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Conexion {
    // 1. CORREGIDO: Ruta limpia para MySQL (sin espacios al inicio)
    String Url = "jdbc:mysql://localhost:3306/Sistema";
    // Si tu MySQL tiene contraseña, cámbialo por: "jdbc:mysql://localhost:3306/sistema_empleados?user=root&password=TUPASSWORD"
    String User = "root"; 
    String Password = "123456789"; // Pon aquí tu contraseña de MySQL si tienes una
    
    Connection con = null;

    public Conexion() {
        try {
          
            
            // 3. CORREGIDO: Conexión con usuario y contraseña de MySQL
             con=(Connection)DriverManager.getConnection(Url,User,Password);
            System.out.println("Conexión establecida con éxito a MySQL.");
            
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e);
        }
    }

    // Para operaciones estructurales: INSERT, UPDATE, DELETE
    public int ejecutarSentenciaSQL(String strSentenciaSQL) {
        try {
            PreparedStatement pstm = con.prepareStatement(strSentenciaSQL);
            pstm.execute();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error al ejecutar sentencia: " + e);
            return 0;
        }
    }

    // Para operaciones de extracción: SELECT
    public ResultSet consultarRegistros(String strSentenciaSQL) {
        try {
            PreparedStatement pstm = con.prepareStatement(strSentenciaSQL);
            ResultSet respuesta = pstm.executeQuery();
            return respuesta;
        } catch (Exception e) {
            System.out.println("Error al consultar registros: " + e);
            return null;
        }
    }
}