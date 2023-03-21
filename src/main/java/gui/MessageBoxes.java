package gui;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;


/**
 * Diese Klasse ermöglicht es DialogBoxen zu erstellen,
 * um mit dem Benutzer zu kommunizieren.
 *
 * @author Yanik Recke
 */
public class MessageBoxes {

    /**
     * Fragt den Nutzer, ob eine Aktion wirklich durchgeführt werden soll oder nicht.
     *
     * @param message - Text, sollte eine Frage enthalten, die beschreibt was passieren wird
     * @return - true, wenn Benutzer zustimmt, false, wenn er ablehnt
     */
    public static boolean askForConfirmation(String title, String question, String message) {
        if(message == null || message.equals("")) {
            throw new IllegalArgumentException("Die Nachricht darf weder null noch leer sein.");
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(message);
        alert.setContentText(question);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }


    /**
     * Öffnet eine Standard-Message-Box, die eine Nachricht enthält.
     *
     * @param message - Die anzuzeigende Nachricht
     * @param content - Der anzuzeigende Content (Untertitel)
     */
    public static void infoMessageBox(String title, String message, String content) {
        if(message == null || message.equals("") || content == null || content.equals("")) {
            throw new IllegalArgumentException("Die Nachricht oder der Content darf weder null noch leer sein.");
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(message);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
