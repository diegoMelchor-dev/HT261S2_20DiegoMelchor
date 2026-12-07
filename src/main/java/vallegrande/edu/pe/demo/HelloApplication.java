package vallegrande.edu.pe.demo;

import javafx.application.Application;
import javafx.stage.Stage;
import vallegrande.edu.pe.demo.view.Vistas;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Vistas.mostrar(stage, "menu-view.fxml", "TechFix Solutions - Menu principal");
    }

    public static void main(String[] args) {
        launch();
    }
}