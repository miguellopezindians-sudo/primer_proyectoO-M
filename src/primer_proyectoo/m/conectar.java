
package primer_proyectoo.m;

import java.sql.*;
import javax.swing.*;


public class conectar {
    Connection conect = null;
    public Connection conexion() {
    try {
        Class.forName("com.mysql.jdbc.Driver");
        conect = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/programacion_poo", 
            "root", 
            "root"
        );
        //JOptionPane.showMessageDialog(null, "CONECTADO AL SERVIDOR");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "NO SE ENCONTRO EL SERVIDOR: " + e.getMessage());
    }
    return conect;
}
    
}
