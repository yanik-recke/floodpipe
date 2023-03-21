package logic;

import java.util.*;


/**
 * Diese Klasse realisiert das Spielboard. Die Anzahl der Zeilen und Spalten, sowie der
 * prozentuale Anteil an Mauerstücken wird hier verwendet, um z.B. zu berechnen
 * welche Pipes geflutet sind und welche nicht.
 *
 * @author Yanik Recke
 */
public class Board {
    /** Zweidimensionaler Array mit den Spielstücken */
    private Piece[][] gameField;
    /** Ob der Überlaufmodus ein- oder ausgeschaltet ist */
    private boolean overflow;


    /**
     * Konstruktor, der die Angaben für das Spielbrett übernimmt
     *
     * @param gameField - Spielfeld mit Belegung
     */
    Board(Piece[][] gameField, boolean overflow) {
        this.gameField = gameField;
        this.overflow = overflow;
    }


    boolean checkIfFieldIsSolved(Position source, Piece[][] field) {
        Queue<Position> queue = new LinkedList<>();
        Set<Position> visited = new HashSet<>();
        Set<Position> pipes = new HashSet<>();
        queue.add(source);

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                if (field[x][y].getPieceType() != PieceType.WALL) {
                    pipes.add(new Position(x, y));
                }
            }
        }

        while (!queue.isEmpty()) {
            Position pos = queue.poll();

            for (Opening opening : field[pos.getX()][pos.getY()].getOpenings()) {
                Opening opp = opening.getOppositeOpening();

                int tempX;
                int tempY;

                switch (opening) {
                    case TOP -> {
                        tempX = pos.getX();
                        tempY = pos.getY() - 1;
                    }

                    case RIGHT -> {
                        tempX = pos.getX() + 1;
                        tempY = pos.getY();
                    }

                    case DOWN -> {
                        tempX = pos.getX();
                        tempY = pos.getY() + 1;
                    }

                    default -> {
                        tempX = pos.getX() - 1;
                        tempY = pos.getY();
                    }
                }

                if (tempX >= 0 && tempX < field.length
                && tempY >= 0 && tempY < field[tempX].length) {
                    if (!visited.contains(new Position(tempX, tempY))) {
                        if (field[tempX][tempY].getOpenings().contains(opp)) {
                            queue.add(new Position(tempX, tempY));
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }

                pipes.remove(pos);
                visited.add(pos);
            }

        }

        return pipes.size() == 0;
    }


    /**
     * Dieser Konstruktor bekommt ein Board im String Format und
     * wandelt es in die richtige Belegung etc. um.
     * Es wird angenommen, dass nur Strings mit der korrekten Belegung
     * übergeben werden. Für Mauern wird ein "x" verwendet
     *
     * @param boardAsString - das Spielboard in String Darstellung
     * @param overflow - ob der Überlaufmodus an oder aus ist
     */
    Board(String boardAsString, boolean overflow) {
        this.overflow = overflow;
        String[] arr = boardAsString.split("\\n");

        this.gameField = new Piece[arr[0].length()][arr.length];

        for (int x = 0; x < arr[0].length(); x++) {
            for (int y = 0; y < arr.length; y++) {

                switch (arr[y].charAt(x)) {
                    // -------------Linien
                    case '━' -> gameField[x][y] = new Piece(EnumSet.of(Opening.RIGHT, Opening.LEFT));

                    case '┃' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.DOWN));


                    // --------------Kurven
                    case '┏' -> gameField[x][y] = new Piece(EnumSet.of(Opening.RIGHT, Opening.DOWN));

                    case '┓' -> gameField[x][y] = new Piece(EnumSet.of(Opening.DOWN, Opening.LEFT));

                    case '┛' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.LEFT));

                    case '┗' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT));


                    // ---------------T-Pipes
                    case '┳' -> gameField[x][y] = new Piece(EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT));

                    case '┫' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.DOWN, Opening.LEFT));

                    case '┻' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.LEFT));

                    case '┣' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN));


                    // ---------------Sackgassen
                    case '╹' -> gameField[x][y] = new Piece(EnumSet.of(Opening.TOP));

                    case '╺' -> gameField[x][y] = new Piece(EnumSet.of(Opening.RIGHT));

                    case '╻' -> gameField[x][y] = new Piece(EnumSet.of(Opening.DOWN));

                    case '╸' -> gameField[x][y] = new Piece(EnumSet.of(Opening.LEFT));

                    // Wenn leer oder "x", dann Mauer
                    default -> gameField[x][y] = new Piece(EnumSet.of(Opening.NONE));
                }
            }
        }
    }


    /**
     * Gibt den Array mit den Spielstücken drin wieder.
     * Also das Spielfeld.
     *
     * @return - den Array mit den Spielstücken
     */
    Piece[][] getGameField() {
        return this.gameField;
    }


    /**
     * Rotiert ein Spielstück 90 Grad nach rechts
     *
     * @param position - die Position des zu rotierenden Stücks
     * @param count - die Anzahl der Rotationen
     */
    void rotateFieldRight(Position position, int count) {
        gameField[position.getX()][position.getY()].rotateRight(count);
    }


    /**
     * Rotiert ein Spielstück um 90 Grad nach links
     *
     * @param position - die Position des zu rotierenden Stücks
     */
    void rotateFieldLeft(Position position) {
        gameField[position.getX()][position.getY()].rotateLeft(1);
    }


    /**
     * Setzt ein Spielstück mit übergebenem Typ
     * an eine übergebene Position.
     *
     * @param position - die Position
     * @param type - der Typ des Spielstücks
     */
    void setPiece(Position position, PieceType type) {
        this.gameField[position.getX()][position.getY()] = new Piece(type);
    }

    /**
     * Prüft, ob das Spielfeld gelöst wurde oder nicht.
     * Ein Spielfeld gilt als gelöst, wenn alle Rohre geflutet sind
     * und kein Rohr mehr eine offenstehende Öffnung hat.
     *
     * @return - true, wenn das Spielfeld gelöst ist, false, wenn nicht
     */
    public boolean isFieldSolved(List<List<Position>> filledPipes) {
        boolean solved = true;
        boolean found = false;

        for (int x = 0; (x < gameField.length) && (solved); x++) {
            for (int y = 0; (y < gameField[x].length) && (solved); y++) {
                // Wenn das Spielstück keine Mauer ist, kann geprüft werden, ob es gefüllt ist
                if (!gameField[x][y].getPieceType().equals(PieceType.WALL)) {
                    // Prüfen, ob Rohr gefüllt ist
                    Iterator<List<Position>> it = filledPipes.iterator();

                    while (it.hasNext() && !found) {
                        found = it.next().contains(new Position(x, y));
                    }

                    if(!found) {
                        solved = false;
                    } else {
                        if(hasOpenOpenings(new Position(x, y))) {
                            solved = false;
                        }
                    }
                }
            }
        }

        return solved;
    }


    /**
     * Prüft, ob eine übergebene Pipe eine
     * offenstehende Endung hat.
     *
     * @param pos - die Position des zu prüfenden Spielstücks
     * @return - true, wenn die Pipe eine offenstehende Öffnung hat, false, wenn nicht
     */
    private boolean hasOpenOpenings(Position pos) {
        Piece piece = gameField[pos.getX()][pos.getY()];
        // Wenn das Spielstück eine Wall ist, dann kann es keine Öffnung haben
        if(piece.getPieceType() == PieceType.WALL) {
            return false;
        }

        boolean hasOpenOpenings = false;
        Iterator<Opening> iterate = piece.getOpenings().iterator();

        while(iterate.hasNext() && !hasOpenOpenings) {
            switch (iterate.next()) {
                case TOP -> {
                    int tempX = pos.getX();
                    int tempY = pos.getY() - 1;

                    // Prüfen ob Position über der Pipe noch auf dem Spielfeld liegt
                    if (!isPositionValid(new Position(tempX, tempY))) {
                        // Wenn die Position invalide ist muss geprüft werden, ob der Überlaufmodus an ist
                        if (!this.overflow || !(gameField[tempX][gameField[0].length - 1].getOpenings().contains(Opening.DOWN))) {
                            hasOpenOpenings = true;
                        }
                    } else {
                        // Wenn das Nachbarstück eine Mauer oder ein Rohr ohne entsprechende Öffnung ist:
                        hasOpenOpenings = (gameField[tempX][tempY].getPieceType() == PieceType.WALL) || !(gameField[tempX][tempY].getOpenings().contains(Opening.DOWN));
                    }
                }

                case DOWN -> {
                    int tempX = pos.getX();
                    int tempY = pos.getY() + 1;

                    // Prüfen ob Position über der Pipe noch auf dem Spielfeld liegt
                    if (!isPositionValid(new Position(tempX, tempY))) {
                        // Wenn die Position invalide ist muss geprüft werden, ob der Überlaufmodus an ist
                        if (!this.overflow || !(gameField[tempX][0].getOpenings().contains(Opening.TOP))) {
                            hasOpenOpenings = true;
                        }
                    } else {
                        // Wenn das Nachbarstück eine Mauer oder ein Rohr ohne entsprechende Öffnung ist:
                        hasOpenOpenings = (gameField[tempX][tempY].getPieceType() == PieceType.WALL) || !(gameField[tempX][tempY].getOpenings().contains(Opening.TOP));
                    }
                }

                case RIGHT -> {
                    int tempX = pos.getX() + 1;
                    int tempY = pos.getY();

                    // Prüfen ob Position über der Pipe noch auf dem Spielfeld liegt
                    if (!isPositionValid(new Position(tempX, tempY))) {
                        // Wenn die Position invalide ist muss geprüft werden, ob der Überlaufmodus an ist
                        if (!this.overflow || !(gameField[0][tempY].getOpenings().contains(Opening.LEFT))) {
                            hasOpenOpenings = true;
                        }
                    } else {
                        // Wenn das Nachbarstück eine Mauer oder ein Rohr ohne entsprechende Öffnung ist:
                        hasOpenOpenings = (gameField[tempX][tempY].getPieceType() == PieceType.WALL) || !(gameField[tempX][tempY].getOpenings().contains(Opening.LEFT));
                    }
                }

                case LEFT -> {
                    int tempX = pos.getX() - 1;
                    int tempY = pos.getY();

                    // Prüfen ob Position über der Pipe noch auf dem Spielfeld liegt
                    if (!isPositionValid(new Position(tempX, tempY))) {
                        // Wenn die Position invalide ist muss geprüft werden, ob der Überlaufmodus an ist
                        if (!this.overflow || !(gameField[gameField.length - 1][tempY].getOpenings().contains(Opening.RIGHT))) {
                            hasOpenOpenings = true;
                        }
                    } else {
                        // Wenn das Nachbarstück eine Mauer oder ein Rohr ohne entsprechende Öffnung ist:
                        hasOpenOpenings = (gameField[tempX][tempY].getPieceType() == PieceType.WALL) || !(gameField[tempX][tempY].getOpenings().contains(Opening.RIGHT));
                    }
                }
            }
        }

        return hasOpenOpenings;
    }


    /**
     * Prüft, ob ein Rohrstück mit einer offenen
     * Öffnung auf dem Spielfeld existiert
     *
     * @return true, wenn eine offene Endung gefunden wurde, false, wenn nicht
     */
    boolean pipeWithOpenOpeningsExists(){
        boolean foundOpenOpening = false;

        for(int x = 0; (x < gameField.length) && !foundOpenOpening; x++) {
            for (int y = 0; (y < gameField[x].length) && !foundOpenOpening; y++) {
                if (hasOpenOpenings(new Position(x, y))) {
                    foundOpenOpening = true;
                }
            }
        }

        return foundOpenOpening;
    }


    /**
     * Wenn sich die Position auf dem Feld befindet, dann ist
     * die Person valide, wenn nicht, dann ist die Position invalide
     *
     * @param position - die Position, welche zu prüfen ist
     * @return - true, wenn Position auf Spielfeld, false, wenn nicht
     */
    private boolean isPositionValid(Position position) {
        return (position.getX() >= 0) && (position.getX() < gameField.length)
                && (position.getY() >= 0) && (position.getY() < gameField[0].length);
    }


    /**
     * Diese Methode gibt eine Liste von Listen wieder. In der 0. Liste befinden
     * sich alle im ersten Tick gefüllten Rohre, in der 1. Liste die Rohre, die im
     * zweiten Tick gefüllt werden, usw.
     *
     * @param position - die Position der Pipe
     * @return - Liste, die alle aktuell gefluteten Pipes enthält
     */
    List<List<Position>> getFilledPipes(Position position) {
        int x = position.getX();
        int y = position.getY();
        int tick = 0;

        List<List<Position>> filled = new ArrayList<>();
        List<Position> visited = new ArrayList<>();

        Piece currPiece = gameField[x][y];

        if (currPiece.getPieceType() == PieceType.WALL) {
            throw new IllegalArgumentException(
                    "This method must not be called with the position of a wall.");
        }

        filled.add(new ArrayList<>());
        filled.get(tick).add(position);
        visited.add(position);

        boolean done = false;

        while (!done) {
            filled.add(new ArrayList<>());
            for (Position pos : filled.get(tick)) {
                Piece piece = gameField[pos.getX()][pos.getY()];
                // Prüfen der Nachbarn des Spielstücks
                for (Opening opening : piece.getOpenings()) {
                    switch (opening) {
                        /*
                         * Wenn die Position auf dem Spielfeld ist und nicht der Position der Source entspricht, wird
                         * geprüft, ob sich an der Stelle eine Pipe befindet, wenn ja, dann werden die Öffnungen verglichen und dann
                         * die Pipe gefüllt und die Methode rekursiv aufgerufen
                         */
                        case TOP ->
                            addToFill(new Position(pos.getX(), pos.getY() - 1), visited, filled, Opening.TOP, tick);

                        case DOWN ->
                            addToFill(new Position(pos.getX(), pos.getY() + 1), visited, filled, Opening.DOWN, tick);

                        case RIGHT ->
                            addToFill(new Position(pos.getX() + 1, pos.getY()), visited, filled, Opening.RIGHT, tick);

                        case LEFT ->
                            addToFill(new Position(pos.getX() - 1, pos.getY()), visited, filled, Opening.LEFT, tick);

                    }
                }
            }

            // Wenn kein Nachbar mehr gefunden wurde, der gefüllt werden kann, fertig
            if (filled.get(tick + 1).size() == 0) {
                done = true;
                // Leere Liste entfernen
                filled.remove(tick + 1);
            } else {
                tick++;
            }
        }

        return filled;
    }


    /**
     * Prüft, ob eine Position gefüllt ist oder nicht.
     * Fügt diese dann in die übergeben Liste "filled" hinzu.
     *
     * @param pos - die Position, die zu prüfen ist
     * @param visited - bereits geprüfte Positionen
     * @param filled - die gefüllten Rohre
     * @param opening - Öffnung des Nachbars, über welche diese Position gefüllt werden könnte
     * @param tick - der Tick in den die Position bei tatsächlicher Füllung eingefügt werden soll
     */
    private void addToFill(Position pos, List<Position> visited,
                           List<List<Position>> filled, Opening opening, int tick) {
        int tempX = pos.getX();
        int tempY = pos.getY();
        Position neighPos;

        if (isPositionValid(new Position(tempX, tempY))) {
            if ((gameField[tempX][tempY].getPieceType() != PieceType.WALL)
                    && !visited.contains((neighPos = new Position(tempX, tempY)))) {
                if (gameField[tempX][tempY].getOpenings().contains(opening.getOppositeOpening())) {
                    filled.get(tick + 1).add(neighPos);
                    visited.add(neighPos);
                }
            }
        } else if (this.overflow) {
            Position wrapped = wrapAround(opening, pos);
            tempX = wrapped.getX();
            tempY = wrapped.getY();

            if ((gameField[tempX][tempY].getPieceType() != PieceType.WALL)
                    && !visited.contains((neighPos = new Position(tempX, tempY)))) {
                if (gameField[tempX][tempY].getOpenings().contains(opening.getOppositeOpening())) {
                    filled.get(tick + 1).add(neighPos);
                    visited.add(neighPos);
                }
            }
        }
    }


    /**
     * Berechnet die Koordinaten am anderen
     * Spielfeldende / -anfang, falls über
     * den Rand gelaufen wird.
     * Für den Überlaufmodus.
     *
     * @param direction - Richtung in die übergelaufen wird
     * @param pos - Position
     * @return - neue Position
     */
    private Position wrapAround(Opening direction, Position pos) {
        Position newPos = null;

        switch (direction) {
            case TOP -> newPos = new Position(pos.getX(), gameField[0].length - 1);
            case RIGHT -> newPos = new Position(0, pos.getY());
            case DOWN -> newPos = new Position(pos.getX(), 0);
            case LEFT -> newPos = new Position(gameField.length - 1, pos.getY());
        }

        return newPos;
    }


    Piece[][] cloneField() {
        Piece[][] clone = new Piece[gameField.length][gameField[0].length];

        for (int x = 0; x < gameField.length; x++) {
            for (int y = 0; y < gameField[x].length; y++) {
                clone[x][y] = new Piece(gameField[x][y].getOpenings());
            }
        }

        return clone;
    }


    /**
     * Fügt dem Spielfeld eine Reihe gefüllt mit Mauern hinzu.
     */
    void addRowToGameField(){
        Piece[][] newField = new Piece[gameField.length][gameField[0].length + 1];

        for (int x = 0; x < newField.length; x++) {
            System.arraycopy(this.gameField[x], 0, newField[x], 0, this.gameField[x].length);
            newField[x][newField[0].length - 1] = new Piece(PieceType.WALL);
        }

        this.gameField = newField;
    }


    /**
     * Entfernt eine Reihe aus dem Spielfeld.
     */
    boolean removeRowFromGameField() {
        if (gameField[0].length - 1 > 0) {
            Piece[][] newField = new Piece[gameField.length][gameField[0].length - 1];

            for (int x = 0; x < newField.length; x++) {
                System.arraycopy(this.gameField[x], 0, newField[x], 0, this.gameField[x].length - 1);
            }

            this.gameField = newField;

            return true;
        }

        return false;
    }


    /**
     * Fügt dem aktuellen Spielfeld eine Spalte gefüllt mit Mauern hinzu.
     */
    void addColToGameField() {
        Piece[][] newField = new Piece[gameField.length + 1][gameField[0].length];

        // Array kopieren
        System.arraycopy(this.gameField, 0, newField, 0, this.gameField.length);

        // Neu dazugekommene Zellen füllen
        for (int y = 0; y < newField[0].length; y++) {
            newField[newField.length - 1][y] = new Piece(PieceType.WALL);
        }

        this.gameField = newField;
    }


    /**
     * Entfernt eine Spalte aus dem aktuellen Spielfeld.
     */
    boolean removeColFromGameField() {
        if (gameField.length - 1 > 0) {
            Piece[][] newField = new Piece[gameField.length - 1][gameField[0].length];

            System.arraycopy(this.gameField, 0, newField, 0, newField.length);

            this.gameField = newField;

            return true;
        }

        return false;
    }


    /**
     * Schaltet den Überlaufmodus ein oder aus.
     *
     * @param isEnabled - ob der Überlaufmodus ein- oder ausgeschaltet sein soll
     */
    void setOverflowMode(boolean isEnabled){
        this.overflow = isEnabled;
    }


    /**
     * Getter für den booleschen Wert, ob der
     * Überlaufmodus ein- oder ausgeschaltet ist.
     *
     * @return true, wenn der Überlaufmodus eingeschaltet ist, false, wenn nicht
     */
    boolean isOverflowModeEnabled(){
        return this.overflow;
    }

}
