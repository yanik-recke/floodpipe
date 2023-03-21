package logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


/**
 * Diese Tests prüfen, ob die Anzahl der Mauerstücke
 * auf einem generierten Spielfeld unter der maximalen
 * Begrenzung liegen. Die Tests wurden ausgelagert, da viele
 * verschiedene generierte Spielfelder getestet werden und dies
 * eine Weile dauern kann.
 *
 * @author Yanik Recke
 */
public class AmountOfWallsTest {

    //-----------------------------------------Anzahl der Mauern testen
    @Test
    public void testNumberOfWalls_On10x15SizedFieldWith5PercentWalls() {
        // ein neues Spiel erstellt automatisch auch ein zufälliges Board
        Game game = new Game(10, 15, 5, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        // 5 Prozent von insgesamt 150 Feldern sind 7,5. Nachkommastellen werden abgeschnitten, also 7
        int maxNumberOfWalls = 7;
        int counter = 0;

        // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
        for (Piece[] piece : pieces) {
            for (Piece value : piece) {
                if (value.getPieceType() == PieceType.WALL)
                    counter++;
            }
        }

        assertTrue(maxNumberOfWalls >= counter);
    }


    @Test
    public void testNumberOfWalls_On2x2SizedFieldWith10PercentWalls() {
        // ein neues Spiel erstellt automatisch auch ein zufälliges Board
        Game game = new Game(2, 2, 10, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        int maxNumberOfWalls = 0;
        int counter = 0;

        // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
        for (Piece[] piece : pieces) {
            for (Piece value : piece) {
                if (value.getPieceType() == PieceType.WALL)
                    counter++;
            }
        }

        assertTrue(maxNumberOfWalls >= counter);
    }


    @Test
    public void testNumberOfWalls_On6x12SizedFieldWith10PercentWalls() {
        // ein neues Spiel erstellt automatisch auch ein zufälliges Board
        Game game = new Game(6, 12, 10, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        int maxNumberOfWalls = 7;
        int counter = 0;

        // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
        for (Piece[] piece : pieces) {
            for (Piece value : piece) {
                if (value.getPieceType() == PieceType.WALL)
                    counter++;
            }
        }

        assertTrue(maxNumberOfWalls >= counter);
    }


    @Test
    public void testNumberOfWalls_On10x10SizedFieldWith6PercentWalls() {
        // ein neues Spiel erstellt automatisch auch ein zufälliges Board
        Game game = new Game(10, 10, 6, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        int expectedNumberOfWalls = 6;
        int counter = 0;

        // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
        for (Piece[] piece : pieces) {
            for (Piece value : piece) {
                if (value.getPieceType() == PieceType.WALL)
                    counter++;
            }
        }

        assertTrue(expectedNumberOfWalls >= counter);
    }

    @Test
    public void testNumberOfWalls_manyManyRuns_max7walls_10x15field() {
        for (int i = 0; i < 100000; i++) {
            // ein neues Spiel erstellt automatisch auch ein zufälliges Board
            Game game = new Game(10, 15, 5, false, new FakeGUI(), true);
            Board board = game.getBoard();

            Piece[][] pieces = board.getGameField();

            // 5 Prozent von insgesamt 150 Feldern sind 7,5. Nachkommastellen werden abgeschnitten, also 7
            int maxNumberOfWalls = 7;
            int counter = 0;

            // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
            for (Piece[] piece : pieces) {
                for (Piece value : piece) {
                    if (value.getPieceType() == PieceType.WALL)
                        counter++;
                }
            }

            assertTrue(maxNumberOfWalls >= counter);
        }
    }


    @Test
    public void testNumberOfWalls_manyManyRuns_max0walls_6x6field() {
        for (int i = 0; i < 100000; i++) {
            // ein neues Spiel erstellt automatisch auch ein zufälliges Board
            Game game = new Game(6, 6, 0, false, new FakeGUI(), true);
            Board board = game.getBoard();

            Piece[][] pieces = board.getGameField();

            int counter = 0;

            // Durchlaufen des Arrays und zählen wie viele Mauern gefunden werden
            for (Piece[] piece : pieces) {
                for (Piece value : piece) {
                    if (value.getPieceType() == PieceType.WALL)
                        counter++;
                }
            }

            assertEquals(0, counter);
        }
    }
}
