package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    
    private static final String URL = "jdbc:sqlite:agenda_sefin.db";

    static {
        try (Connection conn = DriverManager.getConnection(URL)) {
            System.out.println("Conexión a la base de datos establecida");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
    
}
