package logic;

import java.util.EnumSet;


/**
 * Klasse zum Abbilden eines Spiels als
 * JSON Datei.
 *
 * @author Yanik Recke
 */
public class GameDataJSON {
    /** Quelle des Spiels */
    private final Position source;
    /** Ob der Überlaufmodus ein- oder ausgeschaltet ist */
    private final boolean isOverflowEnabled;
    /** Die Spielfeldbelegung */
    private final int[][] gameBoard;


    /**
     * Konstruktor, der alle entsprechenden Werte setzt
     *
     * @param source - die Quellposition
     * @param isOverflowEnabled - ob der Überlaufmodus ein- oder ausgeschaltet ist
     * @param gameBoard - die Spielfeldbelegung
     */
    GameDataJSON(Position source, boolean isOverflowEnabled, Piece[][] gameBoard){
        this.source = source;
        this.isOverflowEnabled = isOverflowEnabled;
        this.gameBoard = convertGameFieldToIntArr(gameBoard);
    }


    /**
     * Konvertiert die Spielfeldbelegung in Form eines
     * zweidimensionalen Arrays von Piece in einen zweidimensionalen
     * Array von int. Für eine Konvertierungstabelle bitte in der
     * Dokumentation nachgucken.
     *
     * @param gameBoard - die Spielfeldbelegung als Piece[][]
     * @return - die Spielfeldbelegung als int[][]
     */
    private int[][] convertGameFieldToIntArr(Piece[][] gameBoard){
        int[][] gameBoardAsInt = new int[gameBoard.length][gameBoard[0].length];

        for (int x = 0; x < gameBoard.length; x++) {
            for (int y = 0; y < gameBoard[x].length; y++) {
                for (Opening opening : gameBoard[x][y].getOpenings()) {
                    int toAdd;

                    switch (opening) {
                        case TOP -> toAdd = 1;

                        case RIGHT -> toAdd = 2;

                        case DOWN -> toAdd = 4;

                        case LEFT -> toAdd = 8;

                        default -> toAdd = 0;
                    }

                    gameBoardAsInt[x][y] += toAdd;
                }
            }
        }

        return gameBoardAsInt;
    }


    /**
     * Prüft, ob die Quelle auf dem Spielfeld liegt.
     *
     * @return - true, wenn die Quelle auf dem Spielfeld liegt, false, wenn nicht
     */
    public boolean isSourceValid(){
        return this.source.getX() >= 0
                && this.source.getX() <= (this.gameBoard.length - 1)
                && this.source.getY() >= 0
                && this.source.getY() <= (this.gameBoard[0].length - 1);
    }


    /**
     * Prüft, ob das Spielfeld valide ist. Das Spielfeld
     * ist valide, wenn es nicht weniger bzw. mehr Spalten/Reihen hat als minimal
     * bzw. maximal vorgegeben und keine Öffnungszahl kleiner als
     * 0 oder größer als 14 enthält.
     *
     * @param lowerBoundCol - kleinste mögliche Anzahl an Spalten
     * @param upperBoundCol - größte mögliche Anzahl an Spalten
     * @param lowerBoundRow - kleinste mögliche Anzahl an Reihen
     * @param upperBoundRow - größte mögliche Anzahl an Reihen
     * @return - true, wenn das Feld valide ist, false, wenn nicht
     */
    public boolean isFieldValid(int lowerBoundCol, int upperBoundCol, int lowerBoundRow, int upperBoundRow){
        boolean error = this.gameBoard.length < lowerBoundCol
                || this.gameBoard.length > upperBoundCol
                || this.gameBoard[0].length < lowerBoundRow
                || this.gameBoard[0].length > upperBoundRow;

        for (int x = 0; x < this.gameBoard.length && !error; x++) {
            for (int y = 0; y < this.gameBoard[x].length && !error; y++){
                int num = gameBoard[x][y];

                // invalide Zahlen abfangen  -> Kontrolle des Formats
                if (num < 0 || num >= 15) {
                    error = true;
                }
            }
        }

        if (gameBoard[this.source.getX()][this.source.getY()] == 0) {
            error = true;
        }

        return !error;
    }


    /**
     * Konvertiert ein Spielfeld in Form eines zweidimensionalen int-Arrays
     * in einen zweidimensionalen Piece-Array.
     *
     * @return - Spielfeld als Piece-Array
     */
    protected Piece[][] convertGameFieldToPieceArr() {
        Piece[][] gameBoardAsPieceArr = new Piece[this.gameBoard.length][this.gameBoard[0].length];

        for (int x = 0; x < gameBoard.length; x++) {
            for (int y = 0; y < gameBoard[x].length; y++) {
                int num = gameBoard[x][y];

                EnumSet<Opening> openings = EnumSet.noneOf(Opening.class);

                if ((1 & num) == 0b0001) {
                    openings.add(Opening.TOP);
                }
                if ((2 & num) == 0b0010) {
                    openings.add(Opening.RIGHT);
                }
                if ((4 & num) == 0b0100) {
                    openings.add(Opening.DOWN);
                }
                if ((8 & num) == 0b1000) {
                    openings.add(Opening.LEFT);
                }

                gameBoardAsPieceArr[x][y] = new Piece(EnumSet.copyOf(openings));
                openings.clear();
            }
        }

        return gameBoardAsPieceArr;
    }


    /**
     * Getter für die Quelle des Spiels.
     *
     * @return - die Position der Quelle des Spiels
     */
    Position getSource(){
        return this.source;
    }


    /**
     * Getter für den booleschen Wert, ob
     * der Überlaufmodus ein- oder ausgeschaltet ist.
     *
     * @return - true, wenn der Überlaufmodus eingeschaltet ist, false, wenn nicht
     */
    public boolean getIsOverflowEnabled(){
        return this.isOverflowEnabled;
    }


    /**
     * Gibt die Spaltenanzahl des
     * gespeicherten Feldes wieder.
     *
     * @return - Spaltenanzahl des gespeicherten Feldes
     */
    public int getColCount() {
        return this.gameBoard.length;
    }


    /**
     * Gibt die Reihenanzahl des
     * gespeicherten Feldes wieder.
     *
     * @return - Reihenanzahl des gespeicherten Feldes
     */
    public int getRowCount(){
        if (this.gameBoard.length >= 1) {
            return this.gameBoard[0].length;
        } else {
            return 0;
        }
    }
}