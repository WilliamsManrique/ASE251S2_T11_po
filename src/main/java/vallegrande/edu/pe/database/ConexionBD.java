package vallegrande.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // CONFIGURACIÓN PARA PUERTO 3307
    private static final String URL = "jdbc:mysql://127.0.0.1:3307/sistema_productos?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "williams";  // ← Probablemente vacío

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver MySQL cargado - Conectando a puerto 3307...");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ ¡CONEXIÓN EXITOSA con MySQL en puerto 3307!");
            return conn;

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver no encontrado");
            throw new SQLException("Driver MySQL no encontrado", e);
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
            System.out.println("💡 URL: " + URL);
            throw e;
        }
    }
}