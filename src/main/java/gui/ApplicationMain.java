package gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Klasse, die die Anwendung startet.
 *
 * @author mjo, Yanik Recke
 */
public class ApplicationMain extends Application {

    /**
     * Erstellt die Stage die angezeigt werden soll und übergibt die Stage an die
     * Instanz des Controllers, damit dieser sie auch wieder schließen kann.
     *
     * @param stage - die Stage, die gezeigt wird
     * @throws IOException - Input-Output-Exception
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ApplicationMain.class.getResource("UserInterface.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        UserInterfaceController userInterfaceController = fxmlLoader.getController();
        stage.setTitle("FloodPipe");

        stage.getIcons().add(new Image("/icons/fav-icon-fhw.png"));

        stage.setMinWidth(200);
        stage.setMinHeight(150);

        stage.setScene(scene);
        stage.show();

        //MessageBoxes.infoMessageBox("width: " + stage.getWidth() + " height: " + stage.getHeight(), "");
        userInterfaceController.initData(stage);

        // Steuerung + S soll speichern
        scene.setOnKeyPressed(keyEvent -> {
            if (keyEvent.isControlDown() && keyEvent.getCode() == KeyCode.S) {
                userInterfaceController.menuItemSaveGame.fire();
            }
        });
    }


    /**
     * Main Methode
     *
     * @param args - nicht verwendet
     */
    public static void main(String... args) {
        launch(args);
    }
}
