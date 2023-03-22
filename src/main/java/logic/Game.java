package logic;

import javafx.scene.input.MouseButton;

import java.util.*;


/**
 * Diese Klasse realisiert die Spiellogik des Spiels
 *
 * @author Yanik Recke
 */
public class Game {
    /** Die übergebene GUI */
    private final GUIConnector gui;
    /** Das Spielbrett */
    private final Board gameBoard;
    /** Die Quellposition */
    private Position source;

    /**
     * Konstruktor, der alle wichtigen Einstellungen annimmt. Erstellt das Board und übergibt dem Board die GUI.
     *
     * @param colCount - Anzahl Spalten
     * @param rowCount - Anzahl Reihen
     * @param wallPercentage - Prozentualer Anteil der Mauerstücke
     * @param overflowMode - Ob Überlaufmodus an oder aus ist
     * @param gui - Die GUI
     * @param scramble - Ob die Elemente auf dem Spielfeld zufällig oft rotiert werden sollen
     */
    public Game(int colCount, int rowCount,
                int wallPercentage,
                boolean overflowMode,
                GUIConnector gui,
                boolean scramble) {
        this.gui = gui;
        this.gameBoard = new Board(createBoardConfiguration(colCount,
                rowCount,
                wallPercentage,
                overflowMode),
                overflowMode);

        initPlayingField();

        if (scramble) {
            scrambleAll();
        } else {
            fillAndRefresh();
        }
    }


    /**
     * Konstruktor, der ein Spiel mit den Daten aus dem JSON Format startet.
     *
     * @param gameData - Einstellungen zum Spiel im JSON Format
     * @param gui - die GUI
     */
    public Game(GameDataJSON gameData, GUIConnector gui) {
        this.gui = gui;
        this.source = gameData.getSource();
        gui.setSourceImage(this.source);

        this.gameBoard = new Board(gameData.convertGameFieldToPieceArr(),
                gameData.getIsOverflowEnabled());

        initPlayingField();

        fillAndRefresh();
    }


    public void solve() {
        System.out.println("test");
        Solver.startSolving(gameBoard.getGameField());
    }


    /**
     * Mit diesem Konstruktor kann direkt eine Spielbrettbelegung
     * als String angenommen werden.
     * -
     * Für Tests
     * -
     *
     * @param boardAsString - das Board in String Darstellung
     * @param source - die Quelle
     * @param overflowMode - ob der Überlaufmodus an- oder ausgestellt ist
     * @param gui - GUI
     */
    Game(String boardAsString, Position source,
         boolean overflowMode, GUIConnector gui) {
        this.gui = gui;
        this.gameBoard = new Board(boardAsString, overflowMode);

        if (this.gameBoard.getGameField()[source.getX()][source.getY()].getPieceType() == PieceType.WALL) {
            throw new IllegalArgumentException("You must not define a source on a wall posititon.");
        }

        this.source = source;

        gui.setSourceImage(this.source);

        initPlayingField();

        fillAndRefresh();
    }


    /**
     * Berechnet die gefüllten Rohre
     * und leitet die Füllung auf der
     * GUI ein.
     */
    private void fillAndRefresh(){
        List<List<Position>> filled = gameBoard.getFilledPipes(source);
        gui.refreshGUI(filled);

        // Prüfen, ob Spiel vorbei ist
        if (isGameOver(filled)) {
            gui.finishedGame();
        }
    }


    /**
     * Sorgt einmal dafür, dass jedes Spielstück
     * "gemalt" wird.
     */
    private void initPlayingField() {
        for (int x = 0; x < this.gameBoard.getGameField().length; x++) {
            for (int y = 0; y < this.gameBoard.getGameField()[x].length; y++) {
                Piece piece = gameBoard.getGameField()[x][y];
                gui.setIcon(piece.getPieceType(), piece.getOpenings(), new Position(x, y));
            }
        }

        gui.clearPrevFilled();
    }


    /**
     * Ein Spielzug. Ruft die entsprechende Methode auf dem Board auf,
     * je nachdem welche Maustaste betätigt wurde.
     *
     * @param position - die Position, welche vom Spieler geklickt wurde
     * @param button - Entweder die linke oder die rechte Maustaste
     */
    public void userMove(Position position, MouseButton button) {
        if (gameBoard.getGameField()[position.getX()][position.getY()].getPieceType() != PieceType.WALL) {
            if (button == MouseButton.PRIMARY) {
                gameBoard.rotateFieldLeft(position);
                gui.rotatePieceLeft(position, 1);
            } else if (button == MouseButton.SECONDARY) {
                gameBoard.rotateFieldRight(position, 1);
                gui.rotatePieceRight(position, 1);
            }

            // Wenn es keine Quelle gibt (Editormodus) kann auch nichts gefüllt sein
            if (sourceExists()) {
                fillAndRefresh();
            }
        }
    }


    /**
     * Ändert ein Spielstück auf dem Spielfeld in ein anderes.
     * Wird im Editormodus verwendet.
     *
     * @param position - die Position des zu ändernden Symbol
     * @param pieceType - das Spielstück
     */
    public void changePiece(Position position, PieceType pieceType) {
        if (position.equals(this.source)) {
            // Quelle entfernen, wenn auf Quelle ein Spielstück gesetzt wird
            gui.removeSource(this.source);
            this.source = null;

            gui.refreshGUI(new ArrayList<>());
        }

        gameBoard.setPiece(position, pieceType);
        Piece piece = gameBoard.getGameField()[position.getX()][position.getY()];
        gui.setIcon(piece.getPieceType(), piece.getOpenings(), position);

        if (sourceExists()) {
            gui.clearPrevFilled();
            fillAndRefresh();
        }
    }


    /**
     * Aktualisiert die Quelle. Dient dem Editormodus. Wenn sich an
     * der übergebenen Position eine Mauer befindet, passiert nichts.
     *
     * @param position - die Position der neuen Quelle
     */
    public void changeSource(Position position) {
        assert (position.getX() >= 0);
        assert (position.getX() < this.gameBoard.getGameField().length);
        assert (position.getY() >= 0);
        assert (position.getY() < this.gameBoard.getGameField()[0].length);

        if (gameBoard.getGameField()[position.getX()][position.getY()].getPieceType() != PieceType.WALL) {
            // Wenn es bereits eine Quelle gibt
            if (sourceExists()) {
                // Nur Quelle verändern, wenn die Position eine andere ist
                if(!position.equals(this.source)) {
                    // Alte Quelle entfernen
                    gui.removeSource(this.source);
                    initPlayingField();
                    // Neue Quelle setzen
                    gui.setSourceImage(position);
                }
            } else {
                gui.setSourceImage(position);
            }

            this.source = position;

            fillAndRefresh();
        }
    }


    /**
     * Gibt wieder, ob eine Quelle existiert.
     *
     * @return - true, wenn eine Quelle existiert, false, wenn nicht
     */
    public boolean sourceExists(){
        return this.source != null;
    }


    /**
     * Prüft, ob das Spielfeld gelöst wurde. Methode
     * zum Testen des Algorithmus.
     *
     * @return - true, wenn das Spiel gelöst wurde, false wenn nicht.
     */
    boolean isGameOver(List<List<Position>> filled){
        return gameBoard.isFieldSolved(filled);
    }

    /**
     * Erstellt die Belegung für das Spiel-"brett" mit einem lösbaren
     * Spielfeld in Form eines Arrays von Spielstücken.
     *
     * @param colCount - die Anzahl der Columns
     * @param rowCount - die Anzahl der Rows
     * @param wallPercentage - der prozentuale Anteil der Mauerstücke
     * @param overflowMode - ob der Überlaufmodus an oder aus ist
     * @return - Ein zwei dimensionaler Array von Spielstücken
     */
    private Piece[][] createBoardConfiguration(int colCount, int rowCount, double wallPercentage, boolean overflowMode) {
        PrePiece[][] pieces;
        Piece[][] field;

        Set<Position> possibleNeighbours = new HashSet<>();
        Set<Opening> poolOfOpenings;
        Queue<Position> toCheck;
        Set<Position> emptyPositions, alreadyChecked;

        Position currPos, neighbourPos;

        PrePiece neighbour, piece;

        int x, y, fixed, maxWalls = (int) (colCount * (double) rowCount / 100 * wallPercentage);

        // Beginn Algorithmus
        do {
            // Initialisierung muss hier erfolgen
            pieces = new PrePiece[colCount][rowCount];
            field = new Piece[colCount][rowCount];
            alreadyChecked = new HashSet<>();
            toCheck = new LinkedList<>();
            emptyPositions = new HashSet<>();

            // Feld erstellen, auf dem jede Position leer ist, also keine Position Öffnungen hat
            for (int tempX = 0; tempX < colCount; tempX++) {
                for (int tempY = 0; tempY < rowCount; tempY++) {
                    pieces[tempX][tempY] = new PrePiece();
                    field[tempX][tempY] = new Piece(EnumSet.of(Opening.NONE));
                    emptyPositions.add(new Position(tempX, tempY));
                }
            }

            // Quelle, also erste Position, zufällig setzen
            x = Helpers.generateRandomNumber(colCount - 1, 0);
            y = Helpers.generateRandomNumber(rowCount - 1, 0);

            this.source = new Position(x, y);

            toCheck.add(this.source);

            // Beginn vom Hinzufügen von Öffnungen
            while (toCheck.size() > 0) {
                currPos = toCheck.poll();
                x = currPos.getX();
                y = currPos.getY();

                piece = pieces[x][y];

                // nur Öffnungen hinzufügen, wenn noch nicht mehr oder gleich drei Öffnungen
                if (piece.size() < 3) {
                    // mögliche Öffnungen hinzufügen, bereits vorhandene Öffnungen entfernen
                    poolOfOpenings = new HashSet<>(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN, Opening.LEFT));
                    poolOfOpenings.removeIf(piece.getOpenings()::contains);

                    if (overflowMode) {
                        possibleNeighbours.clear();
                    }

                    /*
                     * Anliegende Position(en) prüfen:
                     *  - auf Spielfeld? (ausser bei Überlaufmodus)
                     *  - schon geprüft?
                     *  - hat schon drei Öffnungen?
                     *
                     * → eine Bedingung nicht erfüllt? Dann ist eine Öffnung in diese Richtung nicht möglich.
                     */
                    for (Opening opening : new HashSet<>(poolOfOpenings)) {
                        boolean outOfBounds;
                        neighbourPos = currPos.getNeighbourToOpening(opening);

                        // wenn Überlaufmodus eingeschaltet ist und Position nicht auf dem Spielfeld liegt → neu berechnen
                        if (overflowMode && isPositionOutOfBounds(colCount, rowCount, neighbourPos)) {
                            neighbourPos = wrapAround(opening, neighbourPos, colCount, rowCount);
                            outOfBounds = false;
                        } else {
                            outOfBounds = isPositionOutOfBounds(colCount, rowCount, neighbourPos);
                        }

                        if (outOfBounds
                                || alreadyChecked.contains(neighbourPos)
                                || pieces[neighbourPos.getX()][neighbourPos.getY()].size() == 3) {
                            poolOfOpenings.remove(opening);
                        } else if (overflowMode && pieces[neighbourPos.getX()][neighbourPos.getY()].size() == 2
                                && possibleNeighbours.contains(neighbourPos)) {
                            // zufällig entscheiden, welche Öffnung "behalten" wird
                            int rdm = Helpers.generateRandomNumber(1, 0);

                            if (rdm == 0) {
                                poolOfOpenings.remove(opening);
                            } else {
                                poolOfOpenings.remove(opening.getOppositeOpening());
                            }

                            possibleNeighbours.add(neighbourPos);
                        } else {
                            possibleNeighbours.add(neighbourPos);
                        }
                    }

                    // wenn ein Spielstück erfolgreich erstellt werden konnte
                    if (createPiece(piece, poolOfOpenings)) {
                        emptyPositions.remove(new Position(x, y));
                        field[x][y] = new Piece(piece.getOpeningsAsEnumSet());

                        for (Opening opening : piece.getOpenings()) {
                            neighbourPos = currPos.getNeighbourToOpening(opening);

                            if (overflowMode && isPositionOutOfBounds(colCount, rowCount, neighbourPos)) {
                                neighbourPos = wrapAround(opening, neighbourPos, colCount, rowCount);
                            }

                            neighbour = pieces[neighbourPos.getX()][neighbourPos.getY()];

                            if (!neighbour.getOpenings().contains(opening.getOppositeOpening())) {
                                neighbour.addOpenings(opening.getOppositeOpening());

                                field[neighbourPos.getX()][neighbourPos.getY()] = new Piece(
                                        pieces[neighbourPos.getX()][neighbourPos.getY()]
                                                .getOpeningsAsEnumSet());

                                emptyPositions.remove(neighbourPos);
                            }

                            if (!toCheck.contains(neighbourPos)
                                    && !alreadyChecked.contains(neighbourPos)) {
                                toCheck.add(neighbourPos);
                            }
                        }
                    }


                    alreadyChecked.add(currPos);
                }
            } // Ende vom Hinzufügen von Öffnungen

            fixed = 0;

            // Prüfen, ob das Spielfeld zu viele Mauern enthält
            if (emptyPositions.size() > maxWalls) {
                Iterator<Position> it = emptyPositions.iterator();

                while (it.hasNext()
                        && ((emptyPositions.size() - fixed) > maxWalls)) {
                    poolOfOpenings = new HashSet<>();
                    currPos = it.next();
                    piece = pieces[currPos.getX()][currPos.getY()];

                    /*
                     * Ermitteln der Öffnungen, die noch möglich sind:
                     *      - Position in Öffnungsrichtung muss auf dem Feld liegen
                     *      - Spielstück in Öffnungsrichtung darf nicht schon Drei Öffnungen haben
                     *      - Spielstück in Öffnungsrichtung darf selbst kein Mauerstück sein
                     *
                     * → Öffnung ist noch möglich
                     */
                    if (overflowMode) {
                        possibleNeighbours.clear();
                    }

                    for (Opening opening : EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN, Opening.LEFT)) {
                        neighbourPos = currPos.getNeighbourToOpening(opening);

                        if (overflowMode && isPositionOutOfBounds(colCount, rowCount, neighbourPos)) {
                            neighbourPos = wrapAround(opening, neighbourPos, colCount, rowCount);
                        }

                        if (!isPositionOutOfBounds(colCount, rowCount, neighbourPos)) {
                            PrePiece neighbourPiece = pieces[neighbourPos.getX()][neighbourPos.getY()];
                            if (neighbourPiece.size() < 3 && neighbourPiece.size() > 0) {

                                if (overflowMode) {
                                    if (neighbourPiece.size() == 2) {
                                        if (!possibleNeighbours.contains(neighbourPos)) {
                                            poolOfOpenings.add(opening);
                                            possibleNeighbours.add(neighbourPos);
                                        }
                                    } else {
                                        poolOfOpenings.add(opening);
                                        possibleNeighbours.add(neighbourPos);
                                    }
                                } else {
                                    poolOfOpenings.add(opening);
                                }
                            }
                        }
                    }

                    // wenn das Piece verändert werden konnte
                    if (createPiece(piece, poolOfOpenings)) {
                        for (Opening opening : piece.getOpenings()) {
                            neighbourPos = currPos.getNeighbourToOpening(opening);

                            if (overflowMode && isPositionOutOfBounds(colCount, rowCount, neighbourPos)) {
                                neighbourPos = wrapAround(opening, neighbourPos, colCount, rowCount);
                            }

                            pieces[neighbourPos.getX()][neighbourPos.getY()].addOpenings(opening.getOppositeOpening());
                            field[neighbourPos.getX()][neighbourPos.getY()] = new Piece(pieces[neighbourPos.getX()][neighbourPos.getY()].getOpeningsAsEnumSet());
                        }

                        fixed++;
                        field[currPos.getX()][currPos.getY()] = new Piece(piece.getOpeningsAsEnumSet());
                    }
                }
            }
        } while ((emptyPositions.size() - fixed) > maxWalls);    // Neustart, falls zu viele Mauern enthalten sind

        // Quelle auf GUI setzen
        gui.setSourceImage(source);

        return field;
    }


    /**
     * Zufällig generieren, welche Art von Spielstück erstellt werden soll und
     * Öffnungen dem Stück über Objekteigene Methode make() hinzufügen.
     *
     * @param piece - das zu modifizierende PrePiece
     * @param poolOfOpenings - mögliche Öffnungen, aus denen ein Spielstück erstellt werden kann
     * @return - true, wenn ein Spielstück erfolgreich erstellt werden konnte, false, wenn nicht
     */
    private boolean createPiece(PrePiece piece, Set<Opening> poolOfOpenings) {
        List<PieceType> possiblePieces = new ArrayList<>(
                List.of(PieceType.TURNPIPE,
                        PieceType.LINEPIPE,
                        PieceType.TPIPE));
        boolean done;

        do {
            done = piece.make(
                    possiblePieces.remove(Helpers.generateRandomNumber(
                            possiblePieces.size() - 1,
                            0)),
                    poolOfOpenings);
        } while (!done && possiblePieces.size() > 0);

        return done;
    }


    /**
     * Prüft, ob eine Position innerhalb der Spielgrenze liegt und
     * ob sie bereits geprüft wurde.
     *
     * @param colCount - Anzahl der Columns
     * @param rowCount - Anzahl der Rows
     * @param position - die zu prüfende Position
     * @return - true, wenn die Position außerhalb liegt, false, wenn sie innerhalb liegt
     */
    boolean isPositionOutOfBounds(int colCount, int rowCount, Position position){
        return (position.getX() < 0)
                || (position.getX() >= colCount)
                || (position.getY() < 0)
                || (position.getY() >= rowCount);
    }


    /**
     * Berechnet die Koordinate am anderen
     * Spielfeldende / -anfang, falls über
     * den Rand gelaufen wird.
     * Für den Überlaufmodus.
     *
     * @param direction - in welche Richtung überlaufen wird
     * @param pos - Position
     * @param colCount - Anzahl Spalten
     * @param rowCount - Anzahl Reihen
     * @return - neue Position
     */
    private Position wrapAround(Opening direction, Position pos, int colCount, int rowCount) {
        Position newPos = null;

        switch (direction) {
            case TOP -> newPos = new Position(pos.getX(), rowCount - 1);
            case RIGHT -> newPos = new Position(0, pos.getY());
            case DOWN -> newPos = new Position(pos.getX(), 0);
            case LEFT -> newPos = new Position(colCount - 1, pos.getY());
        }

        return newPos;
    }


    /**
     * Gibt das aktuelle Board zurück
     *
     * @return - das Spielboard
     */
    Board getBoard(){
        return this.gameBoard;
    }


    /**
     * Gibt die Position der Quelle wieder.
     *
     * @return - die Position der Quelle
     */
    Position getSource(){
        return new Position(this.source.getX(), this.source.getY());
    }


    /**
     * Getter zur Prüfung, ob der Überlaufmodus ein-
     * oder ausgeschaltet ist.
     *
     * @return - true, wenn der Überlaufmodus eingeschaltet ist, false, wenn nicht
     */
    boolean isOverflowModeEnabled(){
        return this.gameBoard.isOverflowModeEnabled();
    }


    /**
     * Gibt die Liste mit den aktuell gefüllten
     * Pipes wieder.
     *
     * @return - die Liste mit den aktuell gefüllten Pipes
     */
    List<List<Position>> getFilledPipes(){
        return gameBoard.getFilledPipes(source);
    }

    /**
     * Rotiert alle Spielstücke auf dem Spielfeld um eine zufällige
     * Anzahl.
     */
    public void scrambleAll() {
        int count;

        for (int x = 0; x < this.gameBoard.getGameField().length; x++) {
            for (int y = 0; y < this.gameBoard.getGameField()[x].length; y++) {
                if (this.gameBoard.getGameField()[x][y].getPieceType() != PieceType.WALL) {
                    count = Helpers.generateRandomNumber(5, 1);
                    gameBoard.rotateFieldRight(new Position(x, y), count);
                    gui.rotatePieceRight(new Position(x, y), count);
                }
            }
        }

        if(sourceExists()) {
            fillAndRefresh();
        }
    }

    /**
     * Konvertiert ein Spiel in die
     * JSON Klasse.
     *
     * @return - JSON Klasse
     */
    public GameDataJSON boardToJson() {
        Piece[][] field = this.gameBoard.getGameField();
        Piece[][] copy = new Piece[field.length][field[0].length];

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                copy[x][y] = new Piece(field[x][y].getOpenings());
            }
        }

        return new GameDataJSON(new Position(this.source.getX(),
                this.source.getY()),
                this.isOverflowModeEnabled(), copy);
    }


    /**
     * Fügt dem aktuellen Spielfeld eine Reihe hinzu.
     */
    public void addRowToGameField() {
        gameBoard.addRowToGameField();

        int y = gameBoard.getGameField()[0].length - 1;
        for(int x = 0; x < gameBoard.getGameField().length; x++) {
            Piece piece = gameBoard.getGameField()[x][y];
            gui.setIcon(piece.getPieceType(), piece.getOpenings(), new Position(x, y));
        }
    }


    /**
     * Entfernt eine Reihe aus dem aktuellen Spielfeld. Wenn
     * die Quelle sich in der zu entfernenden Reihe befindet, wird
     * die Quelle entfernt.
     */
    public void removeRowFromGameField() {
        if (gameBoard.removeRowFromGameField()) {

            // Falls Quelle durch das Entfernen der Zeile auch entfernt wird, dann auf null setzen
            if (sourceExists() && (this.source.getY() >= gameBoard.getGameField()[0].length)) {
                this.source = null;
            }

            initPlayingField();

            if (sourceExists()) {
                fillAndRefresh();
            }
        }
    }


    /**
     * Fügt dem aktuellen Spielfeld eine Spalte hinzu.
     */
    public void addColToGameField() {
        gameBoard.addColToGameField();
        int x = gameBoard.getGameField().length - 1;
        for (int y = 0; y < gameBoard.getGameField()[0].length; y++) {
            Piece piece = gameBoard.getGameField()[x][y];
            gui.setIcon(piece.getPieceType(), piece.getOpenings(), new Position(x, y));
        }
    }


    /**
     * Entfernt eine Spalte aus dem aktuellen Spielfeld. Wenn sich
     * die Quelle in der zu entfernenden Spalte befindet, wird die Quelle entfernt.
     */
    public void removeColFromGameField(){
        if (gameBoard.removeColFromGameField()) {

            // Falls Quelle durch das Entfernen der Zeile auch entfernt wird, dann auf null setzen
            if (sourceExists() && (this.source.getX() >= gameBoard.getGameField().length)) {
                this.source = null;
            }

            initPlayingField();

            if (sourceExists()) {
                fillAndRefresh();
            }
        }
    }


    /**
     * Setzt den Überlaufmodus des aktuellen Spiels.
     *
     * @param isEnabled - ob der Überlaufmodus ein- oder ausgeschaltet ist
     */
    public void setOverflowMode(boolean isEnabled){
        this.gameBoard.setOverflowMode(isEnabled);

        if (sourceExists()) {
            fillAndRefresh();
        }
    }


    /**
     * Füllt das gesamte Spielfeld mit Mauern.
     * Wird vom Editor Modus verwendet.
     */
    public void fillFieldWithWalls() {
        // Entfernen der Quelle, falls eine existiert
        if(sourceExists()) {
            gui.removeSource(this.source);
            this.source = null;
        }

        for(int x = 0; x < this.gameBoard.getGameField().length; x++) {
            for(int y = 0; y < this.gameBoard.getGameField()[x].length; y++) {
                gameBoard.setPiece(new Position(x,y), PieceType.WALL);
                Piece piece = gameBoard.getGameField()[x][y];
                gui.setIcon(piece.getPieceType(), piece.getOpenings(), new Position(x, y));
            }
        }

        gui.clearPrevFilled();
    }

}
