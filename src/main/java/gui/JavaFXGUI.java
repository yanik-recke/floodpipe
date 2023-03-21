package gui;

import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import logic.GUIConnector;
import logic.Position;
import logic.Opening;
import logic.PieceType;

import java.util.*;


/**
 * Die GUI des Spiels. Bekommt durch das GUIConnector Interface
 * "Anweisungen" bzw. Informationen von der Logik.
 *
 * @author Yanik Recke
 */
public class JavaFXGUI implements GUIConnector {
    /** Das GridPane auf dem die Spielstücke angezeigt werden */
    private final GridPane grdPnGameField;
    /** Array mit den korrekt drehbaren Bildern der Spielstücke */
    private ImageView[][] imageViews;
    /** ImageView von der Quelle */
    private final ImageView sourceImage = new ImageView();
    /** Zähler für die Anzahl der gebrauchten Klicks */
    private int clickCounter = 0;
    /** Gibt an, ob der Editormodus ein- oder ausgeschaltet ist */
    private boolean isEditorModeEnabled;
    /** Gibt den Tick des Timers an */
    private int tick;
    /** Die aktuell eingestellte Animationsgeschwindigkeit */
    private AnimationSpeed animationSpeed;
    /** TimerTask, der vom Timer immer wiederholt ausgeführt wird */
    ImprovedTimerTask timerTask;
    /** Liste von Listen von Pipes, die die Pipes enthalten, die während des Timer-Durchlaufs zu füllen sind */
    List<List<Position>> toFill = new ArrayList<>();
    /** Liste mit den Pipes, die im vorherigen Durchlauf gefüllt wurden. */
    Set<Position> prevFilled = new HashSet<>();
    /** ResourceBundle mit den anzuzeigenden Nachrichten in der entsprechenden Sprache */
    final ResourceBundle messages;
    /** MenuItem mit welchem ein Rohrstück in die richtige Position gebracht wird */
    MenuItem mnuItmSolveOne;
    /** MenuItem, welches das Spielfeld löst */
    MenuItem mnuItmSolveAll;


    /**
     * Konstruktor mit dem eine neue Instanz der GUI erstellt werden kann
     *
     * @param grdPnGameField - das GridPane
     * @param imageViews - übergebener Array mit den Layoutern und StackPanes, welche die ImageViews enthalten
     */
    JavaFXGUI(GridPane grdPnGameField,
              ImageView[][] imageViews,
              AnimationSpeed animationSpeed,
              ResourceBundle messages, MenuItem mnuItmSolveOne, MenuItem mnuItmSolveAll) {
        this.grdPnGameField = grdPnGameField;
        this.imageViews = imageViews;
        this.animationSpeed = animationSpeed;
        this.messages = messages;
        this.mnuItmSolveOne = mnuItmSolveOne;
        this.mnuItmSolveAll = mnuItmSolveAll;
        this.isEditorModeEnabled = false;
    }


    @Override
    public void rotatePieceRight(Position position, int count) {
        // Cast zu StackPane nötig, da sonst kompletter Array parallel zum Array mit den ImageViews nötig wäre
        StackPane pane = (StackPane) this.imageViews[position.getX()][position.getY()].getParent();
        double rotation;

        for (int i = 0; i < count; i++) {
            rotation = pane.getRotate();
            pane.setRotate((rotation + 90) % 360);
        }
    }


    @Override
    public void rotatePieceLeft(Position position, int count) {
        // Cast zu StackPane nötig, da sonst kompletter Array parallel zum Array mit den ImageViews nötig wäre
        StackPane pane = (StackPane) this.imageViews[position.getX()][position.getY()].getParent();
        double rotation;

        for(int i = 0; i < count; i++) {
            rotation = pane.getRotate();
            rotation -= 90;

            if (rotation < 0) {
                rotation = 270;
            }

            pane.setRotate(rotation);
        }
    }


    /**
     * Ändert die Ansicht eines Rohres in
     * die leere Ansicht, sofern sie noch
     * nicht auf die leere Ansicht gesetzt ist.
     *
     * @param pos - Position des zu verändernden Rohres
     */
    private void changeToEmpty(Position pos) {
        ImageView image = imageViews[pos.getX()][pos.getY()];
        String path = image.getImage().getUrl();
        path = path.substring(path.lastIndexOf('/'));

        StringBuilder temp = new StringBuilder(path);
        if (!path.contains("empty") && !path.contains("wall")) {
            temp.replace(temp.lastIndexOf("-") + 1, temp.indexOf("."), "empty");
            image.setImage(new Image("/icons" + temp));
        }
    }


    /**
     * Ändert die Ansicht eines Rohres
     * in die gefüllte Ansicht, sofern sie noch
     * nicht auf die gefüllte Ansicht gesetzt ist.
     *
     * @param pos - Position des zu verändernden Rohres
     */
    private void changeToFilled(Position pos) {
        ImageView image = imageViews[pos.getX()][pos.getY()];
        String path = image.getImage().getUrl();
        path = path.substring(path.lastIndexOf('/'));

        StringBuilder temp = new StringBuilder(path);
        if (!path.contains("filled")) {
            temp.replace(temp.lastIndexOf("-") + 1, temp.indexOf("."), "filled");
            image.setImage(new Image("/icons" + temp));
        }
    }


    @Override
    public void setIcon(PieceType type, EnumSet<Opening> openings, Position pos) {
        ImageView image = imageViews[pos.getX()][pos.getY()];
        // Cast zu StackPane nötig, da sonst kompletter Array parallel zum Array mit den ImageViews nötig wäre
        StackPane stackPane = (StackPane) image.getParent();

        if (type == PieceType.WALL) {
            image.setImage(new Image("/icons/wall.png"));
        } else {
            switch (type) {
                case LINEPIPE -> {
                    image.setImage(new Image("/icons/line-pipe-empty.png"));
                    if (openings.containsAll(EnumSet.of(Opening.TOP, Opening.DOWN))) {
                        stackPane.setRotate(0);
                    } else if(openings.containsAll(EnumSet.of(Opening.RIGHT, Opening.LEFT))) {
                        stackPane.setRotate(90);
                    }
                }
                
                case TURNPIPE -> {
                    image.setImage(new Image("/icons/turn-pipe-empty.png"));
                    if (openings.containsAll(EnumSet.of(Opening.RIGHT, Opening.DOWN))) {
                        stackPane.setRotate(0);
                    } else if(openings.containsAll(EnumSet.of(Opening.DOWN, Opening.LEFT))) {
                        stackPane.setRotate(90);
                    } else if(openings.containsAll(EnumSet.of(Opening.TOP, Opening.LEFT))) {
                        stackPane.setRotate(180);
                    } else if(openings.containsAll(EnumSet.of(Opening.TOP, Opening.RIGHT))) {
                        stackPane.setRotate(270);
                    }
                }
                
                case TPIPE -> {
                    image.setImage(new Image("/icons/t-pipe-empty.png"));
                    if(openings.containsAll(EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT))) {
                        stackPane.setRotate(0);
                    } else if(openings.containsAll(EnumSet.of(Opening.DOWN, Opening.LEFT, Opening.TOP))) {
                        stackPane.setRotate(90);
                    } else if(openings.containsAll(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.LEFT))) {
                        stackPane.setRotate(180);
                    } else if(openings.containsAll(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN))) {
                        stackPane.setRotate(270);
                    }
                }
                
                case DEADENDPIPE -> {
                    image.setImage(new Image("/icons/dead-end-pipe-empty.png"));
                    if(openings.containsAll(EnumSet.of(Opening.TOP))) {
                        stackPane.setRotate(0);
                    } else if(openings.containsAll(EnumSet.of(Opening.RIGHT))) {
                        stackPane.setRotate(90);
                    } else if(openings.containsAll(EnumSet.of(Opening.DOWN))) {
                        stackPane.setRotate(180);
                    } else if(openings.containsAll(EnumSet.of(Opening.LEFT))) {
                        stackPane.setRotate(270);
                    }
                }
            }
        }
    }


    @Override
    public void finishedGame() {
        if (this.isEditorModeEnabled) {
            MessageBoxes.infoMessageBox(messages.getString("alert_title"), messages.getString("win_msg_editor"),
                    messages.getString("win_content_editor"));
        } else {
            // Mehr als einen Klick → Plural
            if (clickCounter > 1) {
                MessageBoxes.infoMessageBox(messages.getString("alert_title"), messages.getString("win_msg_multiple_p1")
                                + " " +  clickCounter
                                + " " + messages.getString("win_msg_multiple_p2"),
                        messages.getString("win_msg_content"));

            } else {
                // Weniger als einen Klick → Singular
                MessageBoxes.infoMessageBox(messages.getString("alert_title"), messages.getString("win_msg_single"), messages.getString("win_msg_content"));
            }

            grdPnGameField.setDisable(true);
            mnuItmSolveAll.setDisable(true);
            mnuItmSolveOne.setDisable(true);
        }
    }


    @Override
    public void refreshGUI(List<List<Position>> toFill) {
        // Temporäre Kopie der nach dem aktuellen Durchlauf gefüllten Pipes
        List<List<Position>> tempNewlyFilled = new ArrayList<>();

        for (List<Position> list : toFill) {
            tempNewlyFilled.add(new ArrayList<>(list));
        }

        Set<Position> empty = new HashSet<>();

        for (Position pos : this.prevFilled) {
            boolean contains = false;
            ListIterator<List<Position>> it = toFill.listIterator();
            while (it.hasNext() && !contains) {
                if (it.next().contains(pos)) {
                    contains = true;
                }
            }

            /*
             * Falls eine Position vorher schon gefüllt war,
             * kann sie aus der Liste mit den neu zu füllenden
             * Rohren entfernt werden.
             */
            for (List<Position> curr : tempNewlyFilled) {
                curr.remove(pos);
            }

            if (!contains) {
                empty.add(pos);
            }
        }

        tempNewlyFilled.removeIf(List::isEmpty);

        for (Position pos : empty) {
            changeToEmpty(pos);
        }

        // Entfernen der nicht mehr gefüllten Positionen aus den aktuell zu füllenden Positionen
        for (int i = this.toFill.size() - 1; i >= tick; i--) {
            this.toFill.get(i).removeIf(empty::contains);
            for (List<Position> positions : tempNewlyFilled) {
                this.toFill.get(i).removeIf(positions::contains);
            }
        }

        // Aktuell gefüllte Pipes aktualisieren
        this.prevFilled.clear();

        for (List<Position> list : toFill) {
            this.prevFilled.addAll(list);
        }

        if (isEditorModeEnabled || tempNewlyFilled.size() > 0) {
            fillPipes(tempNewlyFilled);
        }
    }


    /**
     * Diese Methode bekommt zwei Objekte des
     * Collections-Frameworks übergeben. In der Liste
     * von Listen von Positionen befinden sich die Positionen
     * die gefüllt werden müssen und in dem Set befinden sich
     * die Positionen, die nicht mehr gefüllt sind.
     *
     * @param toBeFilled - Liste mit zu füllenden Listen an Positionen, eine Liste repräsentiert einen Tick
     */
    private void fillPipes(List<List<Position>> toBeFilled) {
        if (isEditorModeEnabled) {
            /*
             * Falls während einer Animation der Editormodus eingeschaltet
             * wurde, muss die Animation und damit der laufende Timer, beendet
             * werden und die Animation entsprechend der Eigenschaften des
             * Editormodus (also schnell) beendet werden.
             */
            if (timerTask != null && timerTask.getIsRunning()) {
                // Beenden der Animation (Timer) und Tick auf 0 setzen
                timerTask.cancel();
                this.tick = 0;
                // Zwischenspeicherung der zu füllenden Rohre und Neubeginn der Füllung
                List<List<Position>> temp = new ArrayList<>();
                temp.add(new ArrayList<>(this.prevFilled));

                this.prevFilled.clear();
                refreshGUI(temp);
            } else {
                for (List<Position> tickList : toBeFilled) {
                    for (Position pos : tickList) {
                        changeToFilled(pos);
                    }
                }
            }
        } else {
            // Wenn noch eine Animation am Laufen ist
            if (timerTask != null && timerTask.getIsRunning()) {
                /*
                 * Timer muss gestoppt werden, da toFill verändert wird
                 * und man sonst die List verändert, während eventuell über diese
                 * iteriert wird.
                 */
                timerTask.cancel();

                int temp = tick;

                /*
                 * Hinzufügen der zu neu zu füllenden Positionen in die Liste mit den zu füllenden Positionen
                 * die der Timer abarbeitet
                 */
                if (toBeFilled.size() > 0) {

                    for (List<Position> positions : toBeFilled) {
                        if (temp > this.toFill.size() - 1)
                            this.toFill.add(new ArrayList<>());

                        this.toFill.get(temp).addAll(positions);
                        temp++;
                    }
                }

                // Timer neu starten
                Timer timer = new Timer(true);
                this.timerTask = initTimerTask(timer);
                timer.scheduleAtFixedRate(timerTask, 0, animationSpeed.getDelay());
            // Falls keine Animation lief:
            } else if (toBeFilled.size() > 0) {
                this.toFill = toBeFilled;
                Timer timer = new Timer(true);
                this.timerTask = initTimerTask(timer);
                timer.scheduleAtFixedRate(timerTask, 0, animationSpeed.getDelay());
            }
        }

    }


    /**
     * Initiiert den TimerTask, der für die Animation der
     * Füllung der Rohre verwendet wird.
     *
     * @param timer - der zugehörige Timer, der den Task ausführen wird
     * @return - Instanz des initiierten TimerTasks
     */
    private ImprovedTimerTask initTimerTask(Timer timer) {
        return new ImprovedTimerTask(timer) {
            @Override
            public void run() {
                super.run();

                if (tick < toFill.size()) {
                    for (Position pos : toFill.get(tick)) {
                        changeToFilled(pos);
                    }

                    tick++;
                }

                if (tick >= toFill.size()) {
                    tick = 0;
                    cancel();
                }
            }

        };
    }


    /**
     * Verändert die Animationsgeschwindigkeit des Spiels.
     *
     * @param animationSpeed - die neue Animationsgeschwindigkeit
     */
    void setAnimationSpeed(AnimationSpeed animationSpeed){
        this.animationSpeed = animationSpeed;
    }


    @Override
    public void setSourceImage(Position position) {
        ImageView temp = imageViews[position.getX()][position.getY()];

        /* Man muss die width und height properties erst lösen, da gebundene Properties nicht
         * gesetzt werden dürfen und die width und height properties aber bei Veränderung der Quelle
         * neu gesetzt werden */
        sourceImage.fitWidthProperty().unbind();
        sourceImage.fitHeightProperty().unbind();

        sourceImage.setFitWidth(temp.getFitWidth());
        sourceImage.setFitHeight(temp.getFitHeight());
        sourceImage.setPreserveRatio(false);
        sourceImage.setSmooth(true);

        sourceImage.fitWidthProperty().bind(temp.fitWidthProperty());
        sourceImage.fitHeightProperty().bind(temp.fitHeightProperty());

        sourceImage.setImage(new Image("/icons/source.png"));
        ((StackPane) imageViews[position.getX()][position.getY()].getParent()).getChildren().add(sourceImage);
    }

    @Override
    public void removeSource(Position position) {
        // Cast zu StackPane nötig, da sonst kompletter Array parallel zum Array mit den ImageViews nötig wäre
        StackPane stackPane = (StackPane) imageViews[position.getX()][position.getY()].getParent();
        stackPane.getChildren().remove(sourceImage);
    }

    @Override
    public void clearPrevFilled() {
        this.prevFilled.clear();
    }


    /**
     * Erhöht den Zähler, der zählt, wie viele Klicks
     * der Benutzer zum Lösen eines Spielfelds benötigt.
     */
    void increaseClickCounter(){
        this.clickCounter++;
    }


    /**
     * Setzt den Zähler zurück, der zählt, wie viele Klicks
     * der Benutzer zum Lösen eines Spielfelds benötigt.
     */
    void resetClickCounter(){
        this.clickCounter = 0;
    }


    /**
     * Schaltet in den Editormodus hinein oder aus
     * dem Editormodus heraus.
     *
     * @param isEnabled  - true, wenn der Editormodus eingeschaltet werden soll, false, wenn nicht
     */
    void setEditorMode(boolean isEnabled) {
        this.isEditorModeEnabled = isEnabled;

        /*
         * Beim Einschalten des Editor-Modus wird das
         * GridPane falls es disabled war wieder enabled
         */
        if (isEnabled) {
            this.grdPnGameField.setDisable(false);
        }
    }


    /**
     * Übergibt einen mehrdimensionalen Array mit den ImageViews.
     * Wird z.B. gebraucht, wenn sich die Anzahl der Spalten im
     * Editor-Modus verändert wird.
     *
     * @param imageViews - die korrekt rotierbaren Container
     */
    void setImageViews(ImageView[][] imageViews){
        this.imageViews = imageViews;
    }

}