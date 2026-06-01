package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/panaderia_db",
                    "root",
                    ""
            );

            System.out.println("Conexión exitosa");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return conexion;
    }
}