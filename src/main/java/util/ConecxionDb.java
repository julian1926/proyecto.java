/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author USUARIO
 */
public class ConecxionDb {
    public static final String URL="jdbc:mysql://localhost:3306/";
    public static final String USUARIO="root";
    public static final String CLAVE="J4lian19";
    
    public static Connection getConnexion(){
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("conexion exitosa a la base de datos..");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos. "+e.getMessage());
        }
        return con;
    }
    
}
