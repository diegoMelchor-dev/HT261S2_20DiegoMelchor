package vallegrande.edu.pe.demo.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vallegrande.edu.pe.demo.HelloApplication;

import java.io.IOException;

/**
 * Carga las pantallas FXML y las muestra en la ventana.
 */
public class Vistas {

    private Vistas() {
    }

    public static void mostrar(Stage stage, String fxml, String titulo) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
        Scene scene = new Scene(loader.load());
        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }
}