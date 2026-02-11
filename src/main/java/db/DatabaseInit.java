package db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInit {
    
    public static void initialize() {

        String usuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id_usuario INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "extension TEXT NOT NULL UNIQUE," +
                "area TEXT NOT NULL" +
                ");";

        String insertUsuarios = "INSERT OR IGNORE INTO usuarios (nombre, extension, area) VALUES\n" +
                "('Juan Pérez', '101', 'Ventas'),\n" +
                "('María López', '102', 'Marketing'),\n" +
                "('Carlos García', '103', 'Desarrollo');";

        String llamadas = "CREATE TABLE IF NOT EXISTS llamadas (" +
                "id_llamada INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_usuario INTEGER NOT NULL," +
                "fecha TEXT NOT NULL," +
                "duracion INTEGER NOT NULL," +
                "FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)" +
                ");";

        // Inicialización de la base de datos si es necesario
        try(Connection con = Database.getConnection();
            Statement statement = con.createStatement()) {

            statement.execute(usuarios);
            statement.execute(insertUsuarios);
            System.out.println("BD y catálogos listos");

            statement.execute(llamadas);

            System.out.println("Base de datos inicializada" );
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error inicializando la base de datos", e);
        }
    }
}
