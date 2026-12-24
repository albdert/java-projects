

// imports: javafx, FXMLLoader, etc.
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;

import java.io.IOException;


/**
 * Startpunkt for prosjekt 
 *  
 */
public class App extends Application {

    // App window args
    private static final int WIN_W = 500;
    private static final int WIN_H = 500;

    public static void main( String[] args ) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = new Scene(AppController());
        stage.setScene(scene);
        stage.show();
    }
}
