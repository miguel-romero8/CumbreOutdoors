package cl.cumbreoutdoors;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/cl/cumbreoutdoors/view/main-view.fxml"));
        Scene scene = new Scene(loader.load());

        var cssUrl = App.class.getResource("/cl/cumbreoutdoors/view/styles.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.out.println("No se encontró styles.css en /cl/cumbreoutdoors/view/");
        }

        stage.setTitle("CumbreOutdoors - Gestión de Arriendos");
        stage.setScene(scene);
        stage.show();
    }
}