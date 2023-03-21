package gui;

import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


/**
 * Diese Klasse ist der Controller zu der Settings Oberfläche.
 * Durch diese Klasse kann der Benutzer bequem Einstellungen an der
 * "settings.properties" Datei vornehmen. Sollte die Datei versehentlich gelöscht
 * oder falsch verändert werden, so kann sie über dieses Interface wieder
 * hergestellt werden.
 *
 * @author Yanik Recke
 */
public class SettingsUserInterfaceController implements Initializable {
    /** Die Checkbox zum Ein- oder Ausschalten des Überlaufmodus */
    public CheckBox chckBxOverflow;
    /** Der Button zum Zurücksetzen der Einstellungen */
    public Button bttnResetSettings;
    /** Die ChoiceBox mit den verschiednen Animationsgeschwindigkeiten */
    public ChoiceBox<AnimationSpeed> chcBxAnimationSpeed;
    /** Die ChoiceBox mit der man die Sprache einstellen kann */
    public ChoiceBox<Languages> chcBxLanguage;
    /** Der Slider zum Einstellen des prozentualen Anteils der Mauerstücke */
    public Slider sldrWallPercentage;
    /** Label, welches den prozentualen Anteil der Mauerstücke festlegt */
    public Label lblWallPercentage;
    /** Der Button zum Anwenden der neuen Einstellungen */
    public Button bttnApply;
    /** Spinner zur Angabe der Rows */
    public Spinner<Integer> spnnrRowCount;
    /** Spinner zur Angabe der Columns */
    public Spinner<Integer> spnnrColCount;
    /** Caption für den Spinner der Spalten */
    public Label cptnCols;
    /** Caption für den Spinner der Reihen */
    public Label cptnRows;
    /** Caption für das Dropdown Menü der Animationsgeschwindigkeit */
    public Label cptnAnimation;
    /** Caption für das Dropdown Menü der Sprachauswahl */
    public Label cptnLang;
    /** Caption für den Slider des max. Maueranteils. */
    public Label cptnMaxWalls;

    /** Gibt an, ob Veränderungen vorgenommen wurden, welche noch nicht gespeichert wurden */
    private boolean unsavedChanges = false;
    /** Boolean der angibt, ob gerade auf dem Fenster der Hauptanwendung ein aktives Spiel läuft */
    private boolean activeGame;
    /** Die Stage des Settings Fensters */
    private Stage settingsStage;
    /** Instanz des UserInterfaceControllers */
    private UserInterfaceController controller;
    /** Instanz des SettingsHandler zum Lesen und Schreiben der Settings aus der Datei */
    private SettingsHandler settingsHandler;
    /** ResourceBundle mit allen Strings für die Oberfläche und zur Kommunikation mit dem Benutzer */
    private ResourceBundle messages;

    private SettingsState state;

    /**
     * Initialisierung des Settings Window. Fügt an den Slider für die
     * Prozentzahl der Mauerstücke einen Listener hinzu.
     *
     * @param url - not used
     * @param resourceBundle - not used
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }


    /**
     * Nimmt eine Instanz von UserInterfaceController entgegen. In dieser
     * UserInterfaceController Instanz werden dann auch die neuen Einstellungen gesetzt.
     * Nimmt auch die Stage (die eigene) entgegen, um diese zu schließen.
     *
     * @param activeGame - ob aktuell ein Spiel im Gange ist
     * @param settingsStage - die Stage der Einstellungen
     * @param controller - die Instanz des UserInterfaceControllers
     */
    void initData(boolean activeGame, Stage settingsStage, UserInterfaceController controller, SettingsHandler settingsHandler){
        this.activeGame = activeGame;
        this.settingsStage = settingsStage;
        this.controller = controller;
        this.settingsHandler = settingsHandler;
        this.messages = settingsHandler.getMessageBundle();

        cptnCols.setText(messages.getString("settings_col"));
        cptnRows.setText(messages.getString("settings_row"));
        chckBxOverflow.setText(messages.getString("settings_overflow"));
        cptnAnimation.setText(messages.getString("settings_animation"));
        cptnLang.setText(messages.getString("settings_lang"));
        cptnMaxWalls.setText(messages.getString("settings_wallpercentage"));

        bttnApply.setText(messages.getString("settings_apply"));
        bttnResetSettings.setText(messages.getString("settings_repair"));

        initFields();

        // Listener für Veränderungen des Sliders
        sldrWallPercentage.valueProperty().addListener((observableValue, number, t1) -> {
            // Abschneiden auf 0 Nachkommastellen, für besseres Design
            lblWallPercentage.setText((int) sldrWallPercentage.getValue() + "%");
            unsavedChanges = true;
        });

        /* Listener, damit bei Veränderungen das Spiel neu gestartet werden muss */
        chckBxOverflow.selectedProperty().addListener((obs, oldValue, newValue) -> unsavedChanges = true);

        spnnrColCount.valueProperty().addListener((obs, oldValue, newValue) -> unsavedChanges = true);
        spnnrRowCount.valueProperty().addListener((obs, oldValue, newValue) -> unsavedChanges = true);

        lblWallPercentage.setText((int) sldrWallPercentage.getValue() + "%");

        state = new SettingsState(settingsHandler.getColCount(),
                settingsHandler.getRowCount(),
                settingsHandler.overflowMode(),
                settingsHandler.getAnimationSpeed(),
                settingsHandler.getLanguage(),
                settingsHandler.getWallPercentage());
    }


    /**
     * Diese Methode setzt die Eingaben der Steuerelemente, wie z.B. der
     * TextBox mit der Anzahl der Columns auf die Zahl, die gerade in der
     * settings.properties Datei aktuell ist.
     */
    private void initFields(){
        // Einstellungen einmal laden und die Steuerelemente auf entsprechende Werte setzen
        settingsHandler.loadSettings();

        chckBxOverflow.setSelected(settingsHandler.overflowMode());
        sldrWallPercentage.setValue(settingsHandler.getWallPercentage());
        lblWallPercentage.setText(Integer.toString(settingsHandler.getWallPercentage()));

        chcBxAnimationSpeed.getItems().add(AnimationSpeed.SLOW);
        chcBxAnimationSpeed.getItems().add(AnimationSpeed.MEDIUM);
        chcBxAnimationSpeed.getItems().add(AnimationSpeed.FAST);

        chcBxAnimationSpeed.setValue(settingsHandler.getAnimationSpeed());

        chcBxLanguage.getItems().add(Languages.GERMAN);
        chcBxLanguage.getItems().add(Languages.ENGLISH);

        chcBxLanguage.setValue(settingsHandler.getLanguage());

        spnnrColCount.setValueFactory(new SpinnerValueFactory.
                IntegerSpinnerValueFactory(settingsHandler.MIN_COL_COUNT, settingsHandler.MAX_COL_COUNT));
        spnnrRowCount.setValueFactory(new SpinnerValueFactory.
                IntegerSpinnerValueFactory(settingsHandler.MIN_ROW_COUNT, settingsHandler.MAX_ROW_COUNT));

        spnnrRowCount.getValueFactory().setValue(settingsHandler.getRowCount());
        spnnrColCount.getValueFactory().setValue(settingsHandler.getColCount());

        unsavedChanges = false;
    }


    /**
     * Schließt das aktuelle Spiel und started ein Neues mit den
     * neuen Einstellungen.
     */
    private void restart() {
        // Captions müssen nur geupdated werden, wenn Sprache sich geändert hat
        if (state.lang() != chcBxLanguage.getValue()) {
            this.controller.initCaptions();
        }

        this.controller.newGame(settingsHandler.getColCount(),
                settingsHandler.getRowCount(), settingsHandler.overflowMode(),
                settingsHandler.getWallPercentage());

        this.settingsStage.close();
    }


    /**
     * Wenn der "Anwenden" Button geklickt wird, wird erst geprüft, ob alle Änderungen valide, also
     * den Wertebereichen entsprechen, sind. Wenn ja, dann folgt eine Fallunterscheidung, ob bereits ein
     * Spiel im Gange ist. Wenn ja, wird gefragt, ob das Spiel neu gestartet werden darf, um die Einstellungen
     * anzuwenden. Sollte kein Spiel im Gange sein, wird auch nicht gefragt, ob neu gestartet werden soll.
     * Sollte nur die Animationsgeschwindigkeit verändert worden sein, wird diese einfach direkt
     * geändert.
     *
     * @param ignoredActionEvent - nicht verwendet
     */
    public void onBttnApplyClick(ActionEvent ignoredActionEvent) {
        // Prüfen, ob es überhaupt Änderungen an den Einstellungen gab
        if (unsavedChanges
                && (state.numberCol() != spnnrColCount.getValue()
        || state.numberRow() != spnnrRowCount.getValue()
        || state.overflow() != chckBxOverflow.isSelected()
        || state.lang() != chcBxLanguage.getValue()
        || state.wallPercentage() != sldrWallPercentage.getValue())) {
                // Wenn ein aktives Spiel läuft, muss nachgefragt werden, ob wirklich neu gestartet werden soll
                if (this.activeGame) {
                    // Abfrage, ob das Spiel wirklich neu gestartet werden soll
                    if (MessageBoxes.askForConfirmation(messages.getString("alert_title"),
                            messages.getString("alert_msg"),
                            messages.getString("ask_to_restart"))) {
                        // Einstellungen aktualisieren
                        settingsHandler.setAll(spnnrRowCount.getValue(), spnnrColCount.getValue(), chckBxOverflow.isSelected(), (int) sldrWallPercentage.getValue(), chcBxLanguage.getValue());

                        restart();
                    }
                } else {
                    // Sollte noch kein aktives Spiel laufen, aber es trotzdem Änderungen geben, können die Änderungen einfach durchgeführt werden
                    settingsHandler.setAll(spnnrRowCount.getValue(), spnnrColCount.getValue(), chckBxOverflow.isSelected(), (int) sldrWallPercentage.getValue(), chcBxLanguage.getValue());

                    restart();
                }
        } else {
            MessageBoxes.infoMessageBox(messages.getString("alert_title"), messages.getString("msg_no_changes"),
                    messages.getString("content_no_changes"));
        }
    }


    /**
     * Bei einem Klick auf den "Reparieren" Button, wird die Einstellungsdatei zurückgesetzt
     * und alle Einstellungen auf die Standardwerte gesetzt.
     *
     * @param ignoredActionEvent - not used
     */
    public void onBttnResetSettingsClick(ActionEvent ignoredActionEvent) {
        if (MessageBoxes.askForConfirmation(messages.getString("alert_title"),
                messages.getString("alert_msg"),
                messages.getString("repair_ask"))) {

            if (settingsHandler.resetSettingsFile(messages.getString("reset_confirmation"))) {
                restart();
            } else {
                MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                        messages.getString("repair_error_msg"),
                        messages.getString("repair_error_content"));
            }
        }
    }


    /**
     * Gibt an was passiert, wenn die Animationsgeschwindigkeit geändert wird.
     *
     * @param ignoredActionEvent - not used
     */
    public void onAnimationSpeedChange(ActionEvent ignoredActionEvent) {
        settingsHandler.setAnimationSpeed(AnimationSpeed.getEnum(chcBxAnimationSpeed.getValue().toString()));
        controller.setAnimationSpeedInCurrentGame();
    }


    /**
     * Gibt an was passiert, wenn die Spracheinstellung geändert wird.
     *
     * @param ignoredActionEvent - not used
     */
    public void onLanguageChange(ActionEvent ignoredActionEvent) {
        unsavedChanges = true;
    }
}