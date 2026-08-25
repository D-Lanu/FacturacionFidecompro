package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:derby://localhost:1527/Fidecompro";

    private static final String USUARIO = "Diego";
    private static final String CONTRASENA = "diego";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CONTRASENA
            );

            System.out.println("Conexion exitosa con la base de datos.");

        } catch (SQLException ex) {

            System.out.println(
                    "Error al conectar con la base de datos: "
                    + ex.getMessage()
            );
        }

        return conexion;
    }
}