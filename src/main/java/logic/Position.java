package logic;


import java.util.Objects;

/**
 * Diese Klasse realisiert eine Position mit einer
 * x- und einer y-Koordinate.
 *
 * @author Yanik Recke
 */
public class Position {

    /** x-Koordinate der Position */
    private final int x;
    /** y-Koordinate der Position */
    private final int y;


    /**
     * Konstruktor, der jeweils eine x und eine y Koordinate entgegennimmt
     *
     * @param x - x Koordinate
     * @param y - y Koordinate
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }


    /**
     * Getter, der die x Koordinate wiedergibt
     *
     * @return - die  x Koordinate
     */
    public int getX() {
        return x;
    }


    /**
     * Getter, der die y Koordinate wiedergibt
     *
     * @return - die y Koordinate
     */
    public int getY() {
        return y;
    }


    /**
     * Berechnet und gibt die Position eine
     * über der eigenen wieder.
     *
     * @return - Position über der Aufrufenden
     */
    Position getTopNeighbour(){
        return new Position(this.x, this.y - 1);
    }


    /**
     * Berechnet und gibt die Position eine
     * rechts neben der eigenen wieder.
     *
     * @return - Position rechts neben der Aufrufenden
     */
    Position getRightNeighbour(){
        return new Position(this.x + 1, this.y);
    }


    /**
     * Berechnet und gibt die Position unter
     * der eigenen wieder.
     *
     * @return - die Position unter der Aufrufenden
     */
    Position getDownNeighbour(){
        return new Position(this.x, this.y + 1);
    }


    /**
     * Berechnet die Position links neben
     * der eigenen.
     *
     * @return - Position links neben der Aufrufenden
     */
    Position getLeftNeighbour(){
        return new Position(this.x - 1, this.y);
    }


    /**
     * Gibt die entsprechende Nachbars-position zu einer
     * mitgegebenen Öffnung. Bei NONE wird die eigene Position
     * zurückgegeben.
     *
     * @param opening - die Öffnung zu der, der Nachbar berechnet werden soll
     * @return - die Nachbars-position
     */
    Position getNeighbourToOpening(Opening opening){
        switch(opening){
            case TOP -> {
                return this.getTopNeighbour();
            }
            case RIGHT -> {
                return this.getRightNeighbour();
            }
            case DOWN -> {
                return this.getDownNeighbour();
            }
            case LEFT -> {
                return this.getLeftNeighbour();
            }
            default-> {
                return this;
            }
        }
    }


    /**
     * Überschreiben der equals() Methode, damit nicht mehr die Referenzen,
     * sondern die Koordinaten überschrieben werden
     *
     * @param o - das zu vergleichende Objekt
     * @return - true, wenn die Koordinaten übereinstimme, false, wenn nicht
     */
    @Override
    public boolean equals(Object o) {
        if(o instanceof Position position) {
            return position.getX() == this.getX() && position.getY() == this.getY();
        }
        else
            return false;
    }


    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }


    @Override
    public String toString() {
        return this.x + " | " + this.y;
    }
}