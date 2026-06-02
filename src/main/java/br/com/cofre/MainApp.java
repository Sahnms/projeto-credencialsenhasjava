package br.com.cofre;

import br.com.cofre.dao.DatabaseInitializer;
import br.com.cofre.ui.CofreView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        DatabaseInitializer.initialize();

        CofreView view = new CofreView();
        Scene scene = new Scene(view.getRoot(), 1100, 700);

        stage.setTitle("Cofre de Senhas e Credenciais");
        stage.setMinWidth(980);
        stage.setMinHeight(620);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
