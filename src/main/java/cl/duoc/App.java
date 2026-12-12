package cl.duoc;

import cl.duoc.vista.VentanaPrincipal;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        VentanaPrincipal vista = new VentanaPrincipal();
        vista.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}