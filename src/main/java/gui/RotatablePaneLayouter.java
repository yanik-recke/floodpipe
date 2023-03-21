package gui;

import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;


/**
 * Entnommen von:
 * <a href="https://stackoverflow.com/questions/53109791/fitting-rotated-imageview-into-application-window-scene">Fitting rotated ImageView</a>
 * am 06.09.2022 um 22:34 Uhr
 * -
 * Überschreiben der layoutChildren() Methode, um korrektes Rotieren und Resizing zu ermöglichen.
 *
 * @author Yanik Recke
 */
public class RotatablePaneLayouter extends Region {
    private final Pane child;

    /**
     * Konstruktor der ein Pane entgegennimmt, welches
     * eine beliebige Anzahl an Children enthalten kann, welche sich
     * dann korrekt rotieren lassen
     *
     * @param child - das Pane
     */
    RotatablePaneLayouter(Pane child) {
        getChildren().add(child);
        this.child = child;

        // make sure layout gets invalidated when the child orientation changes
        child.rotateProperty().addListener((observable, oldValue, newValue) -> requestLayout());
    }


    /**
     * Korrektur der Rotation bei 90 bzw 270 Grad
     */
    @Override
    protected void layoutChildren() {
        // set fit sizes:
        // resize child to fit into RotatablePane and correct movement caused by resizing if necessary
        if ((child.getRotate() == 90)||(child.getRotate() == 270)) {
            //vertical
            child.resize( getHeight(), getWidth() ); //exchange width and height
            // and relocate to correct movement caused by resizing
            double delta = (getWidth() - getHeight()) / 2;
            child.relocate(delta,-delta);
        } else {
            //horizontal
            child.resize( getWidth(), getHeight() ); //keep width and height
            //with 0° or 180° resize does no movement to be corrected
            child.relocate(0,0);
        }
    }
}