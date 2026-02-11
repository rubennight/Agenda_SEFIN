package controller;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import service.Usuario;
import service.UsuarioService;

public class DashboardController {

    @FXML
    private VBox sidebar;
    
    @FXML
    private ChoiceBox<String> usuarioChoiceBox;

    private boolean menuOpen = true;
    private final double sidebarWidth = 200;
    
    private UsuarioService usuarioService = new UsuarioService();

    @FXML
    public void initialize() {
        
        // Se ejecuta cuando carga la vista de Inicio
        System.out.println("Dashboard cargado");
        
        // Cargar usuarios en el ChoiceBox
        cargarUsuarios();
    }
    
    private void cargarUsuarios() {
        try {
            List<Usuario> usuarios = usuarioService.getUsuarios();
            List<String> usuarioNombres = new ArrayList<>();
            for (Usuario usuario : usuarios) {
                usuarioNombres.add(String.format("%s - Ext: %s - Área: %s", 
                    usuario.getNombre(), 
                    usuario.getExtension(), 
                    usuario.getArea()));
            }
            usuarioChoiceBox.setItems(FXCollections.observableArrayList(usuarioNombres));
            if (!usuarios.isEmpty()) {
                usuarioChoiceBox.getSelectionModel().selectFirst();
            }
        } catch (Exception e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
        }
    }

    @FXML
    private void toggleMenu() {

        TranslateTransition transition = new TranslateTransition();
        transition.setNode(sidebar);
        transition.setDuration(Duration.millis(300));
        
        if (menuOpen) {
            transition.setToX(-sidebarWidth);
            menuOpen = false;        
        } else {
            transition.setToX(0);
            menuOpen = true;
        }

        transition.play();
    }

}
