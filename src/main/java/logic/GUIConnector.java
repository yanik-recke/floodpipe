package logic;

import java.util.EnumSet;
import java.util.List;


/**
 * Interface, welches die Kommunikation der Logik
 * mit der GUI realisiert.
 *
 * @author Yanik Recke
 */
public interface GUIConnector {

    /**
     * Rotiert das Feld an der gegebenen Koordinate nach rechts
     *
     * @param position - die Position
     */
    void rotatePieceRight(Position position, int count);

    /**
     * Rotiert das Feld an der gegebenen Koordinate nach links
     *
     * @param position - die Position
     */
    void rotatePieceLeft(Position position, int count);


    /**
     * Setzt das Icon/Bild der Pipe auf das Spielfeld
     *
     * @param type - der Type des Spielstücks
     * @param openings - die Öffnungen des Spielstücks
     * @param pos - die Position des Spielstücks
     */
    void setIcon(PieceType type, EnumSet<Opening> openings, Position pos);


    /**
     * Sorgt für das Verhalten der GUI, wenn das Spiel
     * beendet (gewonnen) wurde.
     */
    void finishedGame();


    /**
     * Initiiert die Aktualisierung der Spielelemente auf der GUI.
     * Sorgt dafür, dass die nicht gefluteten Pipes nicht mehr geflutet sind
     * und ruft dann die Methode der zum Fluten der entsprechenden Pipes auf.
     * -
     * Wenn eine leere Liste mit übergeben wird, werden alle Elemente neu
     * dargestellt, d.h. ungefüllt.
     *
     * @param toFill - Liste mit den zu flutenden Pipes
     */
    void refreshGUI(List<List<Position>> toFill);

    /**
     * Platziert die Quelle auf das entsprechende
     * Spielstück
     *
     * @param position - die Position des Spielstücks
     */
    void setSourceImage(Position position);


    /**
     * Entfernt die Quelle von dem übergebenen Spielstück.
     * Sollte das Spielstück nicht die Quelle sein, passiert
     * nichts.
     *
     * @param position - die Position des Spielstücks
     */
    void removeSource(Position position);


    /**
     * Leert die Liste mit den Rohren,
     * die im letzten Zug gefüllt wurden.
     */
    void clearPrevFilled();

}
