package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    static Connection con = null;

    public static Connection abrirConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String urldb = "jdbc:mysql://localhost:3306/construccion-bdd?serverTimezone=UTC";
            String usr = "tu_usuario";
            String psw = "tu_contraseña";
            con = (Connection) DriverManager.getConnection(urldb, usr, psw);
            System.out.println("!!! Conexión exitosa !!!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error >> Driver no Instalado!!");
        } catch (SQLException e) {
            System.out.println("Error >> de conexión con la BD: "+e.getMessage());
        }
        return con;
    }

    public static void cerrarConexion() {
        try {
            if (con != null) {
                con.close();
                System.out.println("!!! La conexion se cerró con éxito !!!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
