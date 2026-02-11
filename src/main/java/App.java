import db.DatabaseInit;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // 🔹 Inicializa BD y catálogos
        DatabaseInit.initialize();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/dashboard.fxml")
        );

        Parent root = loader.load();

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
