package gui;

import javafx.event.EventHandler;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import logic.PieceType;

import java.net.URL;
import java.util.ResourceBundle;


/**
 * Diese Klasse realisiert das Drag-and-Drop Menü des Spiels.
 * Es werden die Spielstücke abgebildet, welche man auf das
 * Spielfeld ziehen kann.
 *
 * @author Yanik Recke
 */
public class EditormodeController implements Initializable {
    /** Das BorderPane des Fensters */
    public BorderPane brdrPn;
    /** Spinner zur Veränderung der Spaltenanzahl */
    public Spinner<Integer> spnnrColCount;
    /** Spinner zur Veränderung der Reihenanzahl */
    public Spinner<Integer> spnnrRowCount;
    /** CheckBox zum Ein- und Ausschalten des Überlaufmodus */
    public CheckBox chckBxOverflow;
    /** Caption für den Spinner der Spalten */
    public Label cptnCol;
    /** Caption für den Spinner der Reihen */
    public Label cptnRows;
    /** Instanz des UserInterfaceControllers, übergeben vom erzeugenden Controller */
    private UserInterfaceController controller;



    /**
     * Erstellt das GridPane in dem die Spielstücke
     * abgebildet werden und bereitet die ImageViews zum
     * Abbilden der Spielstücke vor.
     *
     * @param url - not used
     * @param resourceBundle - not used
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        GridPane grdPn = createGridPane();

        ImageView[][] imageViews = initImages(grdPn);

        setImages(imageViews);

        BorderPane.setMargin(grdPn, new Insets(10,10,10,10));
        brdrPn.setCenter(grdPn);
    }


    /**
     * Einstellen der Steuerelemente zum Verändern der Spalten-/Reihen-
     * anzahl und des Überlaufmodus.
     * Übergabe des erstellenden Controllers und des SettingsHandlers.
     *
     * @param userInterfaceController - Instanz des UserInterfaceControllers
     * @param settingsHandler - Instanz des SettingsHandlers
     */
    void initData(UserInterfaceController userInterfaceController, SettingsHandler settingsHandler) {
        this.controller = userInterfaceController;

        ResourceBundle messages = settingsHandler.getMessageBundle();

        cptnCol.setText(messages.getString("settings_col"));
        cptnRows.setText(messages.getString("settings_row"));
        chckBxOverflow.setText(messages.getString("settings_overflow"));

        spnnrColCount.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(settingsHandler.MIN_COL_COUNT, settingsHandler.MAX_COL_COUNT));
        spnnrRowCount.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(settingsHandler.MIN_ROW_COUNT, settingsHandler.MAX_ROW_COUNT));

        spnnrRowCount.getValueFactory().setValue(settingsHandler.getRowCount());
        spnnrColCount.getValueFactory().setValue(settingsHandler.getColCount());

        chckBxOverflow.setSelected(settingsHandler.overflowMode());

        this.chckBxOverflow.selectedProperty().addListener((obs, oldValue, newValue) -> {
            this.controller.setOverflowModeInCurrentGame(newValue);
            settingsHandler.setOverflowMode(newValue);
        });

        spnnrColCount.valueProperty().addListener((obs, oldValue, newValue) -> {
            // Im Editormodus werden die Changes direkt umgesetzt und an den UserInterfaceController gegeben
            if (newValue > oldValue) {
                this.controller.increaseGridPaneColCount();
            } else {
                this.controller.decreaseGridPaneColCount();
            }

            settingsHandler.setColCount(newValue);
        });

        spnnrRowCount.valueProperty().addListener((obs, oldValue, newValue) -> {
            // Im Editormodus werden die Changes direkt umgesetzt und an den UserInterfaceController gegeben
            if (newValue > oldValue) {
                this.controller.increaseGridPaneRowCount();
            } else {
                this.controller.decreaseGridPaneRowCount();
            }

            settingsHandler.setRowCount(newValue);
        });
    }


    /**
     * Erstellt ein GridPane mit 2 Columns und 3 Rows zum
     * Abbilden der Drag-and-Drop Elemente.
     * -
     * (vgl. <a href="https://lms.fh-wedel.de/mod/wiki/view.php?pageid=166">GridPane erstellen</a>, entnommen am 06.09.2022, 22:30 Uhr)
     * -
     * @return - Das GridPane
     */
    private GridPane createGridPane() {
        int colCount = 3;
        int rowCount = 2;

        GridPane gridpane = new GridPane();

        for (int x = 0; x < colCount; x++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setMinWidth(2);
            col.setPrefWidth(70);
            col.setHgrow(Priority.SOMETIMES);
            gridpane.getColumnConstraints().add(col);
        }

        for (int y = 0; y < rowCount; y++) {
            RowConstraints row = new RowConstraints();
            row.setMinHeight(2);
            row.setPrefHeight(70);
            row.setVgrow(Priority.SOMETIMES);
            gridpane.getRowConstraints().add(row);
        }

        return gridpane;
    }



    /**
     * Erstellt einen Array von ImageViews zugehörig zu
     * einem GridPane. Jedes der ImageViews wird zum GridPane
     * hinzugefügt. Macht jedes der ImageViews "bereit" für
     * Drag-and-Drop.
     *
     * @return - Array mit ImageViews die alle in einem GridPane sind
     */
    private ImageView[][] initImages(GridPane grdPn) {
        int colCount = grdPn.getColumnCount();
        int rowCount = grdPn.getRowCount();

        ImageView[][] imageViews = new ImageView[colCount][rowCount];
        int cellWidth = (int) grdPn.getWidth() / colCount;
        int cellHeight = (int) grdPn.getHeight() / rowCount;
        // bind each Imageview to a cell of the gridpane
        for (int x = 0; x < colCount; x++) {
            for (int y = 0; y < rowCount; y++) {
                //creates an empty imageview
                imageViews[x][y] = new ImageView();

                //image has to fit a cell and mustn't preserve ratio
                imageViews[x][y].setFitWidth(cellWidth);
                imageViews[x][y].setFitHeight(cellHeight);
                imageViews[x][y].setPreserveRatio(false);
                imageViews[x][y].setSmooth(true);

                StackPane stckPn = new StackPane(imageViews[x][y]);

                //add the imageview to the cell
                grdPn.add(stckPn, x, y);

                //the image shall resize when the cell resizes
                imageViews[x][y].fitWidthProperty().bind(grdPn.widthProperty().
                        divide(colCount).subtract(grdPn.getHgap()));
                imageViews[x][y].fitHeightProperty().bind(grdPn.heightProperty().
                        divide(rowCount).subtract(grdPn.getVgap()));


                // RotatablePaneLayouter Draggable machen
                stckPn.setOnDragDetected(new EventHandler<>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        ImageView icon = (ImageView) ((StackPane) mouseEvent.getSource()).getChildren().get(0);

                        Dragboard db = icon.startDragAndDrop(TransferMode.ANY);

                        ClipboardContent content = new ClipboardContent();
                        content.putImage(icon.getImage());
                        db.setContent(content);

                        int grabbedX = GridPane.getColumnIndex(icon.getParent());
                        int grabbedY = GridPane.getRowIndex(icon.getParent());

                        // An 0,0 gerades Stück
                        if (grabbedX == 0 && grabbedY == 0) {
                            controller.setCurrentlyDraggedPiece(PieceType.LINEPIPE);
                        }
                        // An 1,0 T-Pipe
                        else if (grabbedX == 1 && grabbedY == 0) {
                            controller.setCurrentlyDraggedPiece(PieceType.TPIPE);
                        }
                        // An 2,0 Sackgassen Stück
                        else if (grabbedX == 2 && grabbedY == 0) {
                            controller.setCurrentlyDraggedPiece(PieceType.DEADENDPIPE);
                        }
                        // An 0,1 Kurvenstück
                        else if (grabbedX == 0 && grabbedY == 1) {
                            controller.setCurrentlyDraggedPiece(PieceType.TURNPIPE);
                        }
                        // An 1,1 Mauerstück
                        else if (grabbedX == 1 && grabbedY == 1) {
                            controller.setCurrentlyDraggedPiece(PieceType.WALL);
                        }
                        // An 2,1 Quelle
                        if (grabbedX == 2 && grabbedY == 1) {
                            controller.setCurrentlyDraggedPiece(PieceType.SOURCE);
                        }
                    }
                });
            }
        }

        return imageViews;
    }


    /**
     * Setzt die entsprechenden Icons auf dem Auswahlmenü
     * des Drag-and-Drop Fensters
     *
     * @param imageViews - Array mit den imageViews
     */
    private void setImages(ImageView[][] imageViews) {
        // 0,0 -> Gerades Rohr
        imageViews[0][0].setImage(new Image("/icons/line-pipe-empty.png"));
        // 1,0 -> T-Rohr
        imageViews[1][0].setImage(new Image("/icons/t-pipe-empty.png"));
        // 2,0 -> Sackgassen Rohr
        imageViews[2][0].setImage(new Image("/icons/dead-end-pipe-empty.png"));
        // 0,1 -> Kurven Stück
        imageViews[0][1].setImage(new Image("/icons/turn-pipe-empty.png"));
        // 1,1 -> Mauerstück
        imageViews[1][1].setImage(new Image("/icons/wall.png"));
        // 2,1 -> Quelle
        imageViews[2][1].setImage(new Image("/icons/source.png"));
    }

}