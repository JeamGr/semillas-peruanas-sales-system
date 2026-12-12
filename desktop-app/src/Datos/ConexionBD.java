package Datos;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class ConexionBD {

    private Connection cn;

    public Connection Conectar() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");

            String url = System.getenv().getOrDefault(
                "DB_URL",
                "jdbc:mariadb://localhost:3306/sistema_de_ventas"
            );

            String user = System.getenv("DB_USER");
            String password = System.getenv().getOrDefault(
                "DB_PASSWORD", ""
            );

            if (user == null || user.isBlank()) {
                throw new SQLException("DB_USER is not configured");
            }

            cn = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Conexion exitosa");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver MariaDB no encontrado");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Error de conexion");
            e.printStackTrace();
        }

        return cn;
    }
}