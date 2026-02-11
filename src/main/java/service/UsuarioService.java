package service;

import java.sql.*;
import java.util.*;

public class UsuarioService {
    
    private static final String DB_URL = "jdbc:sqlite:agenda_sefin.db";
    
    public List<Usuario> getUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id_usuario, nombre, extension, area FROM usuarios")) {
            
            while (rs.next()) {
                Integer idUsuario = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String extension = rs.getString("extension");
                String area = rs.getString("area");
                
                Usuario usuario = new Usuario(idUsuario, nombre, extension, area);
                
                usuarios.add(usuario);
                
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios: " + e.getMessage());
        }
        
        return usuarios;
    }

    public void agregarUsuario(String nombre, String extension, String area) {
        String sql = "INSERT INTO usuarios (nombre, extension, area) VALUES (?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre);
            pstmt.setString(2, extension);
            pstmt.setString(3, area);
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar usuario: " + e.getMessage());
        }
    }
}
