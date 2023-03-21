package gui;

import com.google.gson.Gson;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logic.Game;
import logic.GameDataJSON;
import logic.Position;
import logic.PieceType;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Diese Klasse ist der Controller für das User Interface.
 *
 * @author mjo, cei, Yanik Recke
 */
public class UserInterfaceController implements Initializable {
    /** Das BorderPane (Hauptcontainer) */
    public BorderPane brdrPnWindow;
    /** Steuerelement zum Starten eines neuen Spiels */
    public MenuItem menuItemNewGame;
    /** Steuerelement zum Speichern einer Spielfeldbelegung */
    public MenuItem menuItemSaveGame;
    /** Steuerelement zum Laden einer Spielfeldbelegung */
    public MenuItem menuItemLoadGame;
    /** Steuerelement zum Beenden des Programms */
    public MenuItem menuItemEndGame;
    /** Steuerelement zum Öffnen des Einstellungsfensters */
    public MenuItem menuItemSettings;
    /** Steuerelement zum Aktivieren des Editormodus */
    public MenuItem menuItemEditormode;
    /** Steuerelement zum zufälligen Rotieren der Rohrstücke im Editor */
    public MenuItem menuItemRotateAll;
    /** Steuerelement, um im Editor-Modus ein neues leeres Feld zu erzeugen */
    public MenuItem menuItemNewEmptyField;
    /** Steuerelement zum Aufruf der Hilfe */
    public MenuItem menuItemHelp;
    /** Obermenü Button für die Editor-Steuerelemente */
    public Menu parentButtonEditor;
    /** Obermenü Button für die Einstellung-Steuerelemente */
    public Menu parentButtonOptions;
    /** Obermenü Button für die Spiel-Steuerelemente */
    public Menu parentButtonGame;
    public MenuItem menuItemSolveOne;
    public MenuItem menuItemSolveAll;
    /** Das GridPane */
    private GridPane grdPn;
    /** Angabe, ob ein Spiel im Gange ist oder nicht */
    private boolean activeGame = false;
    /** Angabe, ob der Editormodus ein- oder ausgeschaltet ist */
    private boolean editorModeEnabled = false;

    /** Die Spielinstanz */
    private Game game;
    /** Array mit den rotierbaren StackPanes, welche wiederum die ImageViews enthalten */
    private ImageView[][] rotatableContainers;
    /** Die "eigene" Stage */
    private Stage stage;
    /** Die Stage des Drag-and-Drop Fensters */
    private Stage dragAndDropMenuStage;
    /** Instanz des SettingsHandler zum Lesen und Schreiben der Einstellungen */
    private SettingsHandler settingsHandler;
    /** Die GUI */
    private JavaFXGUI gui;
    /** Der Typ des Spielstücks, welches gerade im Editor Modus gegriffen/gezogen wird */
    private PieceType currentlyDraggedPiece = null;
    /** Bundle mit den Strings für die Oberfläche und zur Interaktion mit dem Benutzer */
    private ResourceBundle messages;


    /**
     * Erzeugt ein leeres 8x8 GridPane.
     * Lädt
     *
     * @param location not used
     * @param resources not used
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        settingsHandler = new SettingsHandler();
        this.messages = settingsHandler.getMessageBundle();
        initCaptions();
        // Bei Spielstart direkt ein Spielfeld erstellen
        menuItemNewGame.fire();
    }


    /**
     * Bekommt die Stage, damit sich das Fenster wieder
     * selbst schließen kann, sollte das Spiel z.B. neu gestartet
     * werden müssen.
     *
     * @param stage - die Stage
     */
    void initData(Stage stage){
        this.stage = stage;
    }


    /**
     * Startet ein neues Spiel, gibt die Gui, sowie alle anderen wichtigen Angaben an die
     * Logik.
     *
     * @param colCount - Anzahl der columns
     * @param rowCount - Anzahl der rows
     * @param overflowMode - Ob Überlaufmodus an oder aus sein soll
     * @param wallPercentage - Wie viel Prozent der Spielsteine Mauern sein sollen
     */
    void newGame(int colCount, int rowCount, boolean overflowMode, int wallPercentage){
        activeGame = true;

        menuItemSolveOne.setDisable(false);
        menuItemSolveAll.setDisable(false);

        // Erstellen der GUI und Übergeben an das Board und Spiel
        this.grdPn = newGameField(colCount, rowCount);

        this.gui = new JavaFXGUI(this.grdPn,
                this.rotatableContainers,
                settingsHandler.getAnimationSpeed(),
                settingsHandler.getMessageBundle(),
                menuItemSolveOne,
                menuItemSolveAll);
        /* GUI muss wissen, ob der Editormodus ein-
         * oder ausgeschaltet ist
         * (wegen Animationsgeschwindigkeit + Ende des Spiels) */
        gui.setEditorMode(false);

        game = new Game(colCount, rowCount, wallPercentage, overflowMode, this.gui, true);
    }


    /**
     * Erstellt ein neues Spielfeld und fügt es der BorderPane also dem
     * Hauptcontainer hinzu.
     *
     * @param colCount - Anzahl der columns
     * @param rowCount - Anzahl der rows
     * @return - Das neue Spielfeld/GridPane
     */
    private GridPane newGameField(int colCount, int rowCount){
        int MARGIN_VERTICAL = 10;
        int MARGIN_HORIZONTAL = 35;

        // das GridPane erstellen
        GridPane grdPn = createGridPane(colCount, rowCount);

        // die ImageViews in die StackPanes und die StackPanes in den RotatablePaneLayouter -> ins GridPane
        this.rotatableContainers = initImages(grdPn);

        // GridPane ins StackPane einfügen, welches später ins BorderPane eingefügt wird
        StackPane stckPn = new StackPane(grdPn);

        BorderPane.setMargin(stckPn, new Insets(MARGIN_VERTICAL,
                MARGIN_HORIZONTAL,
                MARGIN_VERTICAL,
                MARGIN_HORIZONTAL));

        brdrPnWindow.setCenter(stckPn);

        return grdPn;
    }


    /**
     * Erstellt ein GridPane mit einer übergebenen Anzahl an
     * Zeilen und Spalten.
     * (vgl.
     * <a href="https://lms.fh-wedel.de/mod/wiki/view.php?pageid=166">GridPane erstellen</a>,
     * entnommen am 06.09.2022, 22:30 Uhr)
     *
     * @param colCount - Anzahl columns
     * @param rowCount - Anzahl rows
     * @return - Das GridPane
     */
    private GridPane createGridPane(int colCount, int rowCount){
        int CELL_SIZE_SMALL = 50;
        int CELL_SIZE_BIG = 75;

        GridPane gridpane = new GridPane();

        int width;

        /* Wenn es mehr als 5 Elemente in einer Reihe/Spalte gibt,
         * dann werden die Elemente mit einer
         * kleineren Größe dargestellt. */
        if(colCount > 5 || rowCount > 5)
            width = CELL_SIZE_SMALL;
        else
            width = CELL_SIZE_BIG;

        for (int x = 0; x < colCount; x++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setMinWidth(2);

            col.setPrefWidth(width);

            col.setHgrow(Priority.SOMETIMES);
            gridpane.getColumnConstraints().add(col);
        }


        for (int y = 0; y < rowCount; y++) {
            RowConstraints row = new RowConstraints();
            row.setMinHeight(2);

            row.setPrefHeight(width);

            row.setVgrow(Priority.SOMETIMES);
            gridpane.getRowConstraints().add(row);
        }

        return gridpane;
    }


    /**
     * Diese Methode initialisiert die Elemente, welche dann einem GridPane hinzugefügt werden.
     * Aufgrund eines Bugs in JavaFX verzerren ImageViews, wenn sie nicht quadratisch sind, nach
     * der Rotation beim Resizing. Der Bug (und die Lösung) ist hier genauer erläutert:
     * -
     * <a href="https://stackoverflow.com/questions/53109791/fitting-rotated-imageview-into-application-window-scene">Link</a>
     * -
     * Die ImageViews werden zunächst einem StackPane hinzugefügt, damit diese zentriert dargestellt werden
     * können. Dieses StackPane wird dann bei der Erstellung einer Instanz des RotatablePanelLayouter übergeben.
     * Der Layouter wird dann dem GridPane hinzugefügt. Im Layouter wurde eine Methode von "Region"
     * überschrieben. In der Methode findet die Korrektur der Verzerrung/Verschiebung statt.
     *
     * @return Array von Containern, welche sich korrekt rotieren lassen
     */
    private ImageView[][] initImages(GridPane grdPn) {
        int colCount = grdPn.getColumnCount();
        int rowCount = grdPn.getRowCount();

        ImageView[][] imageViews = new ImageView[colCount][rowCount];

        int cellWidth = (int) grdPn.getWidth() / colCount;
        int cellHeight = (int) grdPn.getHeight() / rowCount;

        // rotierbare Container in die GridPane Zellen einfügen
        for (int x = 0; x < colCount; x++) {
            for (int y = 0; y < rowCount; y++) {
                imageViews[x][y] = createRotatableContainer(cellWidth, cellHeight, x, y, grdPn);
            }
        }

        return imageViews;
    }


    /**
     * Erstellt ein RotatablePaneLayouter mit einem StackPane
     * und einem ImageView als children. Über das ImageView
     * werden die Spielstücke abgebildet.
     *
     * @param imageViewWidth - Breite des ImageView
     * @param imageViewHeight - Höhe des ImageViews
     * @return - ein RotatablePaneLayouter Objekt, welches ein StackPane enthält,
     * welches wiederum ein ImageView enthält.
     */
    private ImageView createRotatableContainer(int imageViewWidth, int imageViewHeight, int x, int y, GridPane grdPn){
        // neues ImageView
        ImageView imageView = new ImageView();

        // Bild soll an die Zelle angepasst sein und Ratio nicht behalten
        imageView.setFitWidth(imageViewWidth);
        imageView.setFitHeight(imageViewHeight);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        // Neues StackPane, um das Bild zu zentrieren
        StackPane stackpane = new StackPane(imageView);

        // ImageView Maße werden an StackPane Maße gebunden
        imageView.fitWidthProperty().bind(stackpane.widthProperty());
        imageView.fitHeightProperty().bind(stackpane.heightProperty());

        RotatablePaneLayouter rotatableContainer = new RotatablePaneLayouter(stackpane);

        /*
         * Hinzufügen eines EventHandlers zu jedem Layouter. Bei einem Klick auf einen
         * Layouter wird seine Position im GridPane ermittelt und dieser Klick dann
         * als Spielzug des Benutzers an die Logik weitergegeben.
         */
        rotatableContainer.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            // Koordinaten der Zelle zu denen das ImageView hinzugefügt wurde
            int clickedX = GridPane.getColumnIndex((RotatablePaneLayouter) (mouseEvent.getSource()));
            int clickedY = GridPane.getRowIndex((RotatablePaneLayouter) (mouseEvent.getSource()));

            if (mouseEvent.getButton() == MouseButton.PRIMARY) {
                // System.out.println(System.currentTimeMillis());
                this.gui.increaseClickCounter();
                this.game.userMove(new Position(clickedX, clickedY), MouseButton.PRIMARY);
            }

            if (mouseEvent.getButton() == MouseButton.SECONDARY) {
                // System.out.println(System.currentTimeMillis());
                this.gui.increaseClickCounter();
                this.game.userMove(new Position(clickedX, clickedY), MouseButton.SECONDARY);
            }

            // Handlen des Mausklick
            mouseEvent.consume();
        });

        // Annehmen jedes TransferModes (Drag & Drop)
        rotatableContainer.setOnDragOver(dragEvent -> dragEvent.acceptTransferModes(TransferMode.ANY));

        rotatableContainer.setOnDragDropped(dragEvent -> {
            Dragboard db = dragEvent.getDragboard();

            if (db.hasImage()) {
                Integer cIndex;
                Integer rIndex;

                /*
                 * Manchmal wird das StackPane als Target erkannt und manchmal das ImageView. Da
                 * man aber die Koordinaten des Targets nur über das GridPane herausfinden kann und
                 * in den Zellen des GridPanes aber nur Objekte der Klasse RotatablePaneLayouter sind,
                 * muss man eine Fallunterscheidung zwischen ImageView und StackPane machen, da
                 * RotatablePaneLayouter -> StackPane -> ImageView
                 */
                if(dragEvent.getTarget().getClass().equals(ImageView.class)){
                    cIndex = GridPane.getColumnIndex((
                            (ImageView) dragEvent.getTarget()).getParent().getParent());
                    rIndex = GridPane.getRowIndex((
                            (ImageView) dragEvent.getTarget()).getParent().getParent());
                } else {
                    cIndex = GridPane.getColumnIndex(((StackPane) dragEvent.getTarget()).getParent());
                    rIndex = GridPane.getRowIndex(((StackPane) dragEvent.getTarget()).getParent());
                }

                int x1 = cIndex;
                int y1 = rIndex;

                switch (this.currentlyDraggedPiece) {
                    case LINEPIPE -> game.changePiece(new Position(x1, y1), PieceType.LINEPIPE);
                    case TPIPE -> game.changePiece(new Position(x1, y1), PieceType.TPIPE);
                    case DEADENDPIPE -> game.changePiece(new Position(x1, y1), PieceType.DEADENDPIPE);
                    case TURNPIPE -> game.changePiece(new Position(x1, y1), PieceType.TURNPIPE);
                    case WALL -> game.changePiece(new Position(x1, y1), PieceType.WALL);
                    case SOURCE -> game.changeSource(new Position(x1, y1));
                    default -> throw new IllegalArgumentException(
                            "Das aktuell gezogene Piece darf zu dieser Zeit nicht null sein.");
                }

                this.currentlyDraggedPiece = null;
            }

            dragEvent.consume();
        });

        grdPn.add(rotatableContainer, x, y);

        return imageView;
    }


    /**
     * Startet ein neues Spiel, falls bereits eins läuft, wird gefragt,
     * ob neu gestartet werden soll.
     *
     * @param ignoredActionEvent - nicht verwendet
     */
    public void onNewGameClick(ActionEvent ignoredActionEvent) {
        // Einstellungen aus der Einstellungsdatei ziehen
        int colCount = settingsHandler.getColCount();
        int rowCount = settingsHandler.getRowCount();
        boolean overflowMode = settingsHandler.overflowMode();
        int wallPercentage = settingsHandler.getWallPercentage();

        if (activeGame) {
            if (MessageBoxes.askForConfirmation(
                    messages.getString("alert_title"),
                    messages.getString("alert_msg"),
                    messages.getString("restart_ask"))){
                newGame(colCount, rowCount, overflowMode, wallPercentage);
            }
        } else{
            activeGame = true;
            newGame(colCount, rowCount, overflowMode, wallPercentage);
        }
    }


    /**
     * Öffnet das Dialogfenster zur Auswahl eines Speicherorts
     * und speichert die Datei an den Ort, sollte der Ort valide sein.
     *
     * @param ignoredActionEvent - nicht verwendet
     */
    public void onSaveGameClick(ActionEvent ignoredActionEvent) {
        if (game.sourceExists()) {
            GameDataJSON gameData = game.boardToJson();

            Gson gson = new Gson();

            try {
                File selectedFile = selectFile(true);

                Writer writer = new FileWriter(selectedFile);

                gson.toJson(gameData, writer);

                writer.close();
            } catch (Exception ex) {
                MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                        messages.getString("not_saved"),
                        messages.getString("not_saved_content"));
            }
        } else {
            MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                    messages.getString("not_saved"),
                    messages.getString("no_source"));
        }
    }


    /**
     * Öffnet das Dialogfenster zur Auswahl einer Datei
     * und versucht diese Datei zu öffnen und zu lesen.
     *
     * @param ignoredActionEvent - nicht verwendet
     */
    public void onLoadGameClick(ActionEvent ignoredActionEvent) {
        File selectedFile = selectFile(false);

        if (selectedFile == null) {
            MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                    messages.getString("no_file_selected"),
                    messages.getString("no_file_selected_content"));
        } else {
            /*
             * Verwendung von "try-with-resource", damit der FileReader
             * automatisch wieder geschlossen wird und nicht die
             * ausgewählte Dateien blockiert, bis das Programm
             * beendet wird.
             */
            try (Reader reader = new FileReader(selectedFile)){
                Gson gson = new Gson();
                GameDataJSON gameDataJSON = gson.fromJson(reader, GameDataJSON.class);
                // Prüfung, ob eingelesene Daten valide sind
                if (gameDataJSON.isFieldValid(settingsHandler.MIN_COL_COUNT,
                        settingsHandler.MAX_COL_COUNT,
                        settingsHandler.MIN_ROW_COUNT,
                        settingsHandler.MAX_ROW_COUNT)
                        && gameDataJSON.isSourceValid()) {
                    this.activeGame = true;

                    // Falls d
                    if (this.settingsHandler.doesSettingsFileExist() || (!this.settingsHandler.doesSettingsFileExist()
                    && this.settingsHandler.resetSettingsFile(messages.getString("settings_file_401")))){
                        // Einstellungen anpassen
                        this.settingsHandler.setColCount(gameDataJSON.getColCount());
                        this.settingsHandler.setRowCount(gameDataJSON.getRowCount());
                        this.settingsHandler.setOverflowMode(gameDataJSON.getIsOverflowEnabled());

                        // Neues GridPane erstellen
                        this.grdPn = newGameField(gameDataJSON.getColCount(), gameDataJSON.getRowCount());

                        // Neue GUI erstellen
                        this.gui = new JavaFXGUI(this.grdPn,
                                this.rotatableContainers,
                                settingsHandler.getAnimationSpeed(),
                                this.settingsHandler.getMessageBundle(),
                                menuItemSolveOne,
                                menuItemSolveAll);

                        this.gui.setEditorMode(this.editorModeEnabled);

                        this.game = new Game(gameDataJSON, this.gui);
                    } else {
                        throw new Exception();
                    }
                } else {
                    throw new Exception();
                }
            } catch(Exception ex) {
                MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                        messages.getString("load_error"),
                        messages.getString("load_error_content"));
            }
        }
    }


    /**
     * Öffnet den Dialog zum Auswählen einer Datei und
     * gibt die ausgewählte Datei wieder.
     *
     * @param saveFile - true, wenn eine Datei gespeichert werden soll, false, wenn eine Datei ausgewählt werden soll
     * @return - die Datei die ausgewählt wurde, null, wenn keine ausgewählt wurde
     */
    private File selectFile(boolean saveFile) {
        /* Herausfinden des aktuellen Verzeichnisses, damit
         * FileChooser im Verzeichnis der .jar geöffnet wird
         * https://stackoverflow.com/questions/320542/how-to-get-the-path-of-a-running-jar-file
         *
         * Entnommen aus der Wiki (https://lms.fh-wedel.de/mod/wiki/view.php?pageid=170), am 25.10.2022, 08:50 Uhr*/
        File currDir = null;
        try {
            currDir = new File(UserInterfaceController.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        } catch (URISyntaxException ex) {
            // Kein Öffnen in falschem Verzeichnis
        }
        FileChooser fileChooser = new FileChooser();
        if (currDir != null) {
            // Sicherstellen, dass im richtigen Verzeichnis geöffnet wird
            fileChooser.setInitialDirectory(currDir.getParentFile());
        }
        fileChooser.setTitle(messages.getString("file_chooser_title"));
        // Öffnen des Fensters und Einstellen, dass .json Dateien geladen werden sollen
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter(messages.getString("json"), "*.json"));

        if (saveFile) {
            return fileChooser.showSaveDialog(stage.getScene().getWindow());
        } else {
            return fileChooser.showOpenDialog(stage.getScene().getWindow());
        }
    }


    /**
     * Schließt das Fenster
     *
     * @param ignoredActionEvent - nicht verwendet
     */
    public void onEndGameClick(ActionEvent ignoredActionEvent) {
        stage.close();
    }


    /**
     * Aktiviert den Editormodus und schaltet bestimmte
     * Kontrollelemente ein/aus, je nachdem, ob der Editor
     * ein- oder ausgeschaltet ist.
     *
     * @param ignoredActionEvent - not used
     * @throws IOException - InputOutput Exception
     */
    public void onEditorModeClick(ActionEvent ignoredActionEvent) throws IOException {
        if (!this.editorModeEnabled) {
            this.editorModeEnabled = true;
            gui.setEditorMode(true);

            menuItemSolveOne.setDisable(true);
            menuItemSolveAll.setDisable(true);

            menuItemEditormode.setText(messages.getString("quit_editor"));
            menuItemRotateAll.setDisable(false);
            menuItemNewEmptyField.setDisable(false);
            menuItemNewGame.setDisable(true);
            menuItemSettings.setDisable(true);

            FXMLLoader editorLoader = new FXMLLoader(getClass().getResource("DragAndDropMenuInterface.fxml"));
            Scene editorScene = new Scene(editorLoader.load());

            EditormodeController editorController = editorLoader.getController();

            dragAndDropMenuStage = new Stage();
            dragAndDropMenuStage.initOwner(this.stage);

            dragAndDropMenuStage.getIcons().add(new Image("/icons/fav-icon-fhw.png"));

            dragAndDropMenuStage.setTitle(messages.getString("editor_title"));
            dragAndDropMenuStage.setScene(editorScene);

            // Mindesthöhe und Mindestbreite setzen
            dragAndDropMenuStage.setMinHeight(200);
            dragAndDropMenuStage.setMinWidth(375);

            dragAndDropMenuStage.show();

            // Verhindert, das das Drag-and-Drop Fenster über das rote X (links oben) geschlossen wird, wenn keine Quelle existiert.
            dragAndDropMenuStage.setOnCloseRequest(e -> {
                if (!game.sourceExists()) {
                    MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                            messages.getString("can_not_quit"),
                            messages.getString("no_source"));
                    e.consume();
                } else {
                    menuItemEditormode.fire();
                }
            });

            editorController.initData(this, this.settingsHandler);
        } else {
            if (game.sourceExists()) {
                this.editorModeEnabled = false;
                gui.setEditorMode(false);

                menuItemSolveOne.setDisable(false);
                menuItemSolveAll.setDisable(false);

                // Klick Counter wieder auf 0 setzen
                gui.resetClickCounter();

                menuItemEditormode.setText(messages.getString("enter_editor"));
                menuItemRotateAll.setDisable(true);
                menuItemNewEmptyField.setDisable(true);
                menuItemNewGame.setDisable(false);
                menuItemSettings.setDisable(false);

                this.dragAndDropMenuStage.close();
            } else {
                MessageBoxes.infoMessageBox(messages.getString("alert_title"),
                        messages.getString("can_not_apply"),
                        messages.getString("no_source"));
            }
        }
    }


    /**
     * Füllt alle Zellen des Spielfelds
     * mit Mauern. Wird vom Editor verwendet.
     *
     * @param ignoredActionEvent - not used
     */
    public void onNewEmptyFieldClick(ActionEvent ignoredActionEvent) {
        game.fillFieldWithWalls();
    }

    /**
     * Rotiert alle auf dem Feld platzierten Pipes zufällig oft.
     * Nur benutzbar, wenn der Editormodus aktiviert ist.
     *
     * @param ignoredActionEvent - not used
     */
    public void onRotateAllClick(ActionEvent ignoredActionEvent) {
        game.scrambleAll();
    }


    /**
     * Öffnet die Spielanleitung
     *
     * @param ignoredActionEvent - not used
     */
    public void onHelpClick(ActionEvent ignoredActionEvent) {
        MessageBoxes.infoMessageBox(messages.getString("help_title"), messages.getString("help_msg"), messages.getString("help_content"));
    }


    /**
     * Aktualisiert die Steuerelemente auf
     * dem UserInterface, damit sie in der
     * richtigen Sprache angezeigt werden.
     */
    void initCaptions() {
        this.messages = settingsHandler.getMessageBundle();

        parentButtonGame.setText(messages.getString("menu_bar_game"));
        parentButtonEditor.setText(messages.getString("menu_bar_editor"));
        parentButtonOptions.setText(messages.getString("menu_bar_settings"));

        menuItemNewGame.setText(messages.getString("menu_bar_new_game"));
        menuItemSaveGame.setText(messages.getString("menu_bar_save_game"));
        menuItemLoadGame.setText(messages.getString("menu_bar_load_game"));
        menuItemEndGame.setText(messages.getString("menu_bar_end_game"));

        menuItemSettings.setText(messages.getString("menu_bar_open_settings"));
        menuItemHelp.setText(messages.getString("menu_bar_help"));

        menuItemRotateAll.setText(messages.getString("menu_bar_rotate_all"));
        menuItemNewEmptyField.setText(messages.getString("menu_bar_new_field"));
        menuItemEditormode.setText(messages.getString("enter_editor"));
    }


    /**
     * Gibt an, was passiert, wenn der Settings Button gedrückt wird
     *
     * @param ignoredActionEvent - not used
     * @throws IOException - InputOutput Exception
     */
    public void onSettingsClick(ActionEvent ignoredActionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SettingsUserInterface.fxml"));
        Scene scene = new Scene(loader.load());
        SettingsUserInterfaceController settingsController = loader.getController();

        Stage settingsStage = new Stage();
        settingsStage.getIcons().add(new Image("/icons/fav-icon-fhw.png"));
        settingsStage.setTitle(messages.getString("settings"));
        settingsStage.setResizable(false);

        if (!editorModeEnabled) {
            settingsStage.initModality(Modality.APPLICATION_MODAL);
        }

        settingsStage.setScene(scene);
        settingsStage.show();

        // Diese Stage übergeben, damit direkt ein neues Spiel erstellt werden kann
        settingsController.initData(activeGame, settingsStage, this, this.settingsHandler);
    }


    /**
     * Über diesen Setter bekommt der UserInterfaceController mitgeteilt,
     * welchen Typ das Spielstück hat, welches gerade vom Benutzer vom Editor
     * Fenster gegriffen/gezogen wird.
     *
     * @param currentlyDraggedPiece - der Typ des Spielstücks
     */
    void setCurrentlyDraggedPiece(PieceType currentlyDraggedPiece){
        this.currentlyDraggedPiece = currentlyDraggedPiece;
    }


    /**
     * Fügt eine Reihe dem GridPane und dem
     * Array mit den Rotatables hinzu und gibt der Logik weiter,
     * dass sich die Spielfeldgröße um eine Reihe erhöht hat.
     */
    void increaseGridPaneRowCount() {
        ImageView[][] newRotatableContainers = new ImageView[this.rotatableContainers.length][this.rotatableContainers[0].length + 1];

        // Neue Reihe zum GridPane hinzufügen
        RowConstraints row = new RowConstraints();
        row.setMinHeight(2);

        row.setPrefHeight(this.grdPn.getRowConstraints().get(0).getPrefHeight());

        row.setVgrow(Priority.SOMETIMES);
        this.grdPn.getRowConstraints().add(row);

        // Array anpassen
        for (int x = 0; x < newRotatableContainers.length; x++) {
            // Kopieren des alten Arrays in den neuen
            System.arraycopy(this.rotatableContainers[x], 0, newRotatableContainers[x], 0, this.rotatableContainers[x].length);
            // Füllen von der letzten Zelle in der letzten Reihe der x. Spalte, da diese leer geblieben ist
            newRotatableContainers[x][newRotatableContainers[x].length - 1] = createRotatableContainer(
                    (int) grdPn.getWidth() / grdPn.getColumnCount(),
                    (int) grdPn.getHeight() / grdPn.getRowCount(), x,
                    newRotatableContainers[x].length - 1, this.grdPn);
        }

        gui.setImageViews(newRotatableContainers);
        this.rotatableContainers =  newRotatableContainers;

        game.addRowToGameField();
    }


    /**
     * Entfernt eine Reihe aus dem GridPane und dem
     * Array mit den Rotatables und gibt der Logik weiter,
     * dass sich das Spielfeld um eine Reihe verringert hat.
     */
    void decreaseGridPaneRowCount() {
        ImageView[][] newRotatableContainers = new ImageView[this.rotatableContainers.length][this.rotatableContainers[0].length - 1];

        // Erst GridPane Reihe leeren, da sonst die Reihe nicht korrekt entfernt wird
        for (int x = 0; x < this.grdPn.getColumnCount(); x++) {
            this.grdPn.getChildren().remove(this.rotatableContainers[x][this.grdPn.getRowCount() - 1].getParent().getParent());
            System.arraycopy(this.rotatableContainers[x], 0, newRotatableContainers[x], 0, this.rotatableContainers[x].length - 1);
        }

        this.grdPn.getRowConstraints().remove(this.grdPn.getRowCount() - 1);


        gui.setImageViews(newRotatableContainers);
        this.rotatableContainers = newRotatableContainers;

        game.removeRowFromGameField();
    }


    /**
     * Fügt eine Spalte dem GridPane und dem
     * Array mit den Rotatables hinzu und gibt der Logik weiter,
     * dass sich die Spielfeldgröße um eine Spalte erhöht hat.
     */
    void increaseGridPaneColCount() {
        ImageView[][] newRotatableContainers = new ImageView[this.rotatableContainers.length + 1][this.rotatableContainers[0].length];

        // Neue Spalte zum GridPane hinzufügen
        ColumnConstraints col = new ColumnConstraints();
        col.setMinWidth(2);

        col.setPrefWidth(this.grdPn.getColumnConstraints().get(0).getPrefWidth());

        col.setHgrow(Priority.SOMETIMES);
        this.grdPn.getColumnConstraints().add(col);

        System.arraycopy(this.rotatableContainers, 0, newRotatableContainers, 0, this.rotatableContainers.length);


        // Array anpassen
        for (int y = 0; y < newRotatableContainers[newRotatableContainers.length - 1].length; y++) {
            newRotatableContainers[newRotatableContainers.length - 1][y] = createRotatableContainer((int) grdPn.getWidth() / grdPn.getColumnCount(), (int) grdPn.getHeight() / grdPn.getRowCount(), newRotatableContainers.length - 1, y, this.grdPn);
        }

        gui.setImageViews(newRotatableContainers);
        this.rotatableContainers =  newRotatableContainers;

        game.addColToGameField();
    }


    /**
     * Entfernt eine Spalte aus dem GridPane, dem Array
     * mit den Rotatables und gibt der Logik weiter,
     * dass sich das Spielfeld um eine Spalte verringert hat.
     */
    void decreaseGridPaneColCount() {
        ImageView[][] newRotatableContainers = new ImageView[this.rotatableContainers.length - 1][this.rotatableContainers[0].length];

        // Erst GridPane Spalte "clearen", da sonst die Spalte nicht korrekt entfernt wird
        for (int y = 0; y < this.grdPn.getRowCount(); y++) {
            this.grdPn.getChildren().remove(this.rotatableContainers[this.grdPn.getColumnCount() - 1][y].getParent().getParent());
        }

        // Array anpassen
        System.arraycopy(this.rotatableContainers, 0, newRotatableContainers, 0, newRotatableContainers.length);


        // Spalte entfernen
        this.grdPn.getColumnConstraints().remove(this.grdPn.getColumnCount() - 1);

        // Array mit den ImageViews aktualisieren
        gui.setImageViews(newRotatableContainers);
        this.rotatableContainers = newRotatableContainers;

        game.removeColFromGameField();
    }


    /**
     * Setzt den Überlaufmodus im aktuellen Spiel auf den
     * übergebenen Wert - wird vom Editormodus verwendet
     *
     * @param isEnabled - Ob der Überlaufmodus ein- oder ausgeschaltet werden soll
     */
    void setOverflowModeInCurrentGame(boolean isEnabled){
        game.setOverflowMode(isEnabled);
    }


    /**
     * Setzt die Animationsgeschwindigkeit des Spiels auf den Wert,
     * der in den Einstellungen steht.
     */
    void setAnimationSpeedInCurrentGame(){
        gui.setAnimationSpeed(settingsHandler.getAnimationSpeed());
    }

    public void onSolveOneClick(ActionEvent actionEvent) {

    }

    public void onSolveAllClick(ActionEvent actionEvent) {

    }
}