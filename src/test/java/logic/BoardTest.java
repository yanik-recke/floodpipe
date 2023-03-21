package logic;

import org.junit.Test;

import java.util.Iterator;
import java.util.List;

import static org.junit.Assert.*;


/**
 * Diese Tests testen die Funktionalität
 * der Board Klasse.
 *
 * @author Yanik Recke
 */
public class BoardTest {

    //-----------------------------------------Prüfen, ob nicht quadratische Felder erstellbar
    @Test
    public void testNonQuadraticFields_1() {
        Game game = new Game(5, 7, 5, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        assertNotEquals(pieces.length, pieces[0].length);
    }


    @Test
    public void testNonQuadraticFields_2() {
        Game game = new Game(10, 15, 5, false, new FakeGUI(), true);
        Board board = game.getBoard();

        Piece[][] pieces = board.getGameField();

        assertNotEquals(pieces.length, pieces[0].length);
    }


    //-----------------------------------------Board as string Konstruktor


    @Test
    public void stringConstructor_1() {
        String strBoard =
                """
                        ┏━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertSame(PieceType.TURNPIPE, board.getGameField()[0][0].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[1][0].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[2][0].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[3][0].getPieceType());

        assertSame(PieceType.LINEPIPE, board.getGameField()[0][1].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[1][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[2][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[3][1].getPieceType());

        assertSame(PieceType.TURNPIPE, board.getGameField()[0][2].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[1][2].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[2][2].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[3][2].getPieceType());

        assertEquals(new Position(0, 0), game.getSource());
    }


    @Test
    public void stringConstructor_WithWalls_1() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertSame(PieceType.WALL, board.getGameField()[0][0].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[1][0].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[2][0].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[3][0].getPieceType());

        assertSame(PieceType.LINEPIPE, board.getGameField()[0][1].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[1][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[2][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[3][1].getPieceType());

        assertSame(PieceType.TURNPIPE, board.getGameField()[0][2].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[1][2].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[2][2].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[3][2].getPieceType());

        assertEquals(new Position(1, 0), game.getSource());
    }


    @Test
    public void stringConstructor_WithWalls_2() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━x
                        """;

        Game game = new Game(strBoard, new Position(1, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertSame(PieceType.WALL, board.getGameField()[0][0].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[1][0].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[2][0].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[3][0].getPieceType());

        assertSame(PieceType.LINEPIPE, board.getGameField()[0][1].getPieceType());
        assertSame(PieceType.DEADENDPIPE, board.getGameField()[1][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[2][1].getPieceType());
        assertSame(PieceType.TURNPIPE, board.getGameField()[3][1].getPieceType());

        assertSame(PieceType.TURNPIPE, board.getGameField()[0][2].getPieceType());
        assertSame(PieceType.TPIPE, board.getGameField()[1][2].getPieceType());
        assertSame(PieceType.LINEPIPE, board.getGameField()[2][2].getPieceType());
        assertSame(PieceType.WALL, board.getGameField()[3][2].getPieceType());

        assertEquals(new Position(1, 0), game.getSource());
    }


    //-----------------------------------------Tests: Alle von der Quelle erreichbaren Rohre gefüllt?


    /**
     * Prüft, ob ein Spielstück in der
     * Liste der gefüllten Pipes eines Spiels ist.
     *
     * @param pos - Position des zu prüfenden Stücks
     * @param game - das Spiel
     * @return - true, wenn das Rohr gefüllt ist, false, wenn nicht
     */
    private static boolean checkIfContains(Position pos, Game game){
        boolean found = false;

        Iterator<List<Position>> it = game.getFilledPipes().iterator();

        while (it.hasNext() && !found) {
            if (it.next().contains(pos)) {
                found = true;
            }
        }

        return found;
    }


    @Test
    public void testIfAllPipesAreReached_twoPipesAreReached() {
        String strBoard =
                """
                        ┏┗┳╸
                        ┃╻┗┓
                        ╻┻━┛
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertTrue(checkIfContains(new Position(0,0), game));
        assertTrue(checkIfContains(new Position(0,1), game));
    }


    @Test
    public void testIfAllPipesAreReached_somePipesAreFilled() {
        String strBoard =
                """
                        ┏━━━━━
                        ┻┻╺┳┳┳
                        ┳┳┳┳┳┳
                        """;

        // Quelle = (0,2)
        Game game = new Game(strBoard, new Position(0, 2), false, new FakeGUI());

        assertTrue(checkIfContains(new Position(0,2), game));
        assertTrue(checkIfContains(new Position(1,2), game));
        assertTrue(checkIfContains(new Position(2,2), game));
        assertTrue(checkIfContains(new Position(3,2), game));
        assertTrue(checkIfContains(new Position(4,2), game));
        assertTrue(checkIfContains(new Position(5,2), game));
    }


    @Test
    public void testIfAllPipesAreReached_differentSourcePosition() {
        // Besonderheit: gleich wie Test 1, aber andere Quelle
        String strBoard =
                """
                        ┏┗┳╸
                        ┃╻┗┓
                        ╻┻━┛
                        """;

        // Quelle = (3,0)
        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertTrue(checkIfContains(new Position(3,0), game));
        assertTrue(checkIfContains(new Position(2,0), game));
        assertTrue(checkIfContains(new Position(1,0), game));

        assertTrue(checkIfContains(new Position(2,1), game));
        assertTrue(checkIfContains(new Position(3,1), game));

        assertTrue(checkIfContains(new Position(3,2), game));
        assertTrue(checkIfContains(new Position(2,2), game));
        assertTrue(checkIfContains(new Position(1,2), game));

        assertTrue(checkIfContains(new Position(1, 1), game));
    }


    @Test
    public void testIfAllPipesAreReached_closedCircle() {
        // Besonderheit: geschlossener Kreis → Gefahr für Endlosaufruf
        String strBoard =
                """
                        ┏━┳━━┓
                        ┃╻┗━━┛
                        ╻┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertTrue(checkIfContains(new Position(0,0), game));
        assertTrue(checkIfContains(new Position(0,1), game));

        assertTrue(checkIfContains(new Position(1,0), game));
        assertTrue(checkIfContains(new Position(2,0), game));
        assertTrue(checkIfContains(new Position(3,0), game));
        assertTrue(checkIfContains(new Position(4,0), game));
        assertTrue(checkIfContains(new Position(5,0), game));

        assertTrue(checkIfContains(new Position(5,1), game));
        assertTrue(checkIfContains(new Position(4,1), game));
        assertTrue(checkIfContains(new Position(3,1), game));
        assertTrue(checkIfContains(new Position(2,1), game));
    }


    @Test
    public void testIfAllPipesAreReached_veryRandom() {
        String strBoard =
                """
                        ┓┃┃╹╹
                        ┳┃┃╹┃
                        ┳┃┃┃┓
                        ┳┃┳┃┓
                        ┏┃┳┃┓
                        """;

        // Quelle = (1,0)
        Game game = new Game(strBoard, new Position(1, 0), false, new FakeGUI());

        assertTrue(checkIfContains(new Position(1,0), game));
        assertTrue(checkIfContains(new Position(1,1), game));
        assertTrue(checkIfContains(new Position(1,2), game));
        assertTrue(checkIfContains(new Position(1,3), game));
        assertTrue(checkIfContains(new Position(1,4), game));
    }


    @Test
    public void testIfAllPipesAreReachedWithOverflow_someWrapArounds() {
        String strBoard =
                """
                        ┃┗┳╸
                        ┃╻┗┓
                        ╻┻━┛
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), true, new FakeGUI());

        assertTrue(checkIfContains(new Position(0,0), game));
        assertTrue(checkIfContains(new Position(0,1), game));
        assertTrue(checkIfContains(new Position(0,2), game));
    }


    @Test
    public void testIfAllPipesAreReachedWithOverflow_someWrapAroundsWithDifferentSource() {
        // Besonderheit: gleich wie Test 1, aber andere Quelle
        String strBoard =
                """
                        ┏┳┳┃
                        ┃╻┗┓
                        ╻┻━┃
                        """;

        // Quelle = (3,0)
        Game game = new Game(strBoard, new Position(0, 0), true, new FakeGUI());

        assertTrue(checkIfContains(new Position(0,0), game));
        assertTrue(checkIfContains(new Position(1,0), game));
        assertTrue(checkIfContains(new Position(2,0), game));

        assertTrue(checkIfContains(new Position(3,0), game));
        assertTrue(checkIfContains(new Position(2,1), game));

        assertTrue(checkIfContains(new Position(3,1), game));
        assertTrue(checkIfContains(new Position(3,2), game));
    }


    @Test
    public void testIfAllPipesAreReachedWithOverflow_manyPipeTypes() {
        String strBoard =
                """
                        ┓┃┃╹╹
                        ┳┃┃╹┃
                        ┳┃┃┃┓
                        ┳┳┳┃┓
                        ┏┃┳┃┓
                        """;

        // Quelle = (1,0)
        Game game = new Game(strBoard, new Position(1, 0), true, new FakeGUI());

        assertTrue(checkIfContains(new Position(1,0), game));
        assertTrue(checkIfContains(new Position(1,1), game));
        assertTrue(checkIfContains(new Position(1,2), game));
        assertTrue(checkIfContains(new Position(1,3), game));
        assertTrue(checkIfContains(new Position(1,4), game));

        assertTrue(checkIfContains(new Position(0,3), game));
        assertTrue(checkIfContains(new Position(2,3), game));
    }


    //-----------------------------------------Tests: Sind alle nicht erreichbaren Rohre ungefüllt?

    @Test
    public void testUnreachablePipes_someNotReached() {
        String strBoard =
                """
                        ┏┗┳╸
                        ┃╻┗┓
                        ╻┻━┛
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertFalse(checkIfContains(new Position(1,0), game));
        assertFalse(checkIfContains(new Position(2,0), game));
        assertFalse(checkIfContains(new Position(3,0), game));

        assertFalse(checkIfContains(new Position(2,1), game));
        assertFalse(checkIfContains(new Position(3,1), game));

        assertFalse(checkIfContains(new Position(3,2), game));
        assertFalse(checkIfContains(new Position(1,2), game));
        assertFalse(checkIfContains(new Position(1,1), game));
    }


    @Test
    public void testUnreachablePipes_twoEnclosedCirclePaths() {
        String strBoard =
                """
                        ┏━┳━━┓
                        ┃╻┗━━┛
                        ╻┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertFalse(checkIfContains(new Position(0,2), game));
        assertFalse(checkIfContains(new Position(1,2), game));
        assertFalse(checkIfContains(new Position(2,2), game));
        assertFalse(checkIfContains(new Position(3,2), game));
        assertFalse(checkIfContains(new Position(4,2), game));
        assertFalse(checkIfContains(new Position(5,2), game));

        assertFalse(checkIfContains(new Position(1,1), game));

    }


    @Test
    public void testUnreachablePipes_almostAllReached() {
        String strBoard =
                """
                        ┏━┃━━┓
                        ┃╻┗━━┛
                        ┗┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertFalse(checkIfContains(new Position(2,0), game));
        assertFalse(checkIfContains(new Position(3,0), game));
        assertFalse(checkIfContains(new Position(4,0), game));
        assertFalse(checkIfContains(new Position(5,0), game));

        assertFalse(checkIfContains(new Position(2,1), game));
        assertFalse(checkIfContains(new Position(3,1), game));
        assertFalse(checkIfContains(new Position(4,1), game));
        assertFalse(checkIfContains(new Position(5,1), game));
    }


    @Test
    public void testUnreachablePipes_oneLineFilled() {
        String strBoard =
                """
                        ━━━━
                        ━━━━
                        ━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertFalse(checkIfContains(new Position(0,1), game));
        assertFalse(checkIfContains(new Position(1,1), game));
        assertFalse(checkIfContains(new Position(2,1), game));
        assertFalse(checkIfContains(new Position(3,1), game));

        assertFalse(checkIfContains(new Position(0,2), game));
        assertFalse(checkIfContains(new Position(1,2), game));
        assertFalse(checkIfContains(new Position(2,2), game));
        assertFalse(checkIfContains(new Position(3,2), game));
    }


    @Test
    public void testUnreachablePipes_2x2field() {
        String strBoard =
                """
                        ━┗
                        ┗┗
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertFalse(checkIfContains(new Position(1,0), game));
        assertFalse(checkIfContains(new Position(0,1), game));
        assertFalse(checkIfContains(new Position(1,1), game));
    }


    @Test
    public void testUnreachablePipesWithOverflow_overflowEnabledSomeWrapArounds() {
        String strBoard =
                """
                        ┏━┳╸
                        ━━┗━
                        ╻┻━┛
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), true, new FakeGUI());

        assertFalse(checkIfContains(new Position(0,2), game));
        assertFalse(checkIfContains(new Position(1,2), game));
        assertFalse(checkIfContains(new Position(2,2), game));
        assertFalse(checkIfContains(new Position(3,2), game));
    }


    @Test
    public void testUnreachablePipesWithOverflow_oneWrapAround() {
        String strBoard =
                """
                        ┣━┳━━┓
                        ┃╻┗━━┛
                        ╻┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), true, new FakeGUI());

        assertFalse(checkIfContains(new Position(1,2), game));
        assertFalse(checkIfContains(new Position(2,2), game));
        assertFalse(checkIfContains(new Position(3,2), game));
        assertFalse(checkIfContains(new Position(4,2), game));
        assertFalse(checkIfContains(new Position(5,2), game));

        assertFalse(checkIfContains(new Position(1,1), game));
    }


    //-----------------------------------------Tests: Gibt es offene Enden auf dem Board?


    @Test
    public void testOpenEnds_threeLines_noOverflow() {
        String strBoard =
                """
                        ━━━━
                        ━━━━
                        ━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertFalse(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertTrue(board.pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEndsWithOverflow_threeLines_withOverflow() {
        String strBoard =
                """
                        ━━━━
                        ━━━━
                        ━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), true, new FakeGUI());
        Board board = game.getBoard();

        assertTrue(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertFalse(board.pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEnds_noOverflowAlmostCircle() {
        // Kein offenstehendes Rohr
        String strBoard =
                """
                        ┏━━━━┓
                        ┃╻╺━━┛
                        ┗┻━━━╸
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertTrue(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertFalse(board.pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEndsWithOverflow_almostCircle() {
        // Kein offenstehendes Rohr
        String strBoard =
                """
                        ┏━━━━┓
                        ┃╻╺━━┛
                        ┗┻━━━╸
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        Board board = game.getBoard();

        assertTrue(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertFalse(game.getBoard().pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEnds_circle_2x2() {
        // Kein offenstehendes Rohr
        String strBoard =
                """
                        ┏┓
                        ┗┛
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0,0), false, new FakeGUI());
        Board board = game.getBoard();

        assertTrue(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertFalse(board.pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEnds_noCircle(){
        String strBoard =
                """
                        ┏━┃━━┓
                        ┃╻┗━━┛
                        ┗┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0,0), false, new FakeGUI());
        Board board = game.getBoard();

        assertFalse(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertTrue(board.pipeWithOpenOpeningsExists());
    }


    @Test
    public void testOpenEnds_noOverflow(){
        String strBoard =
                """
                        ┏━┳━━┓
                        ┃╻┗━━┛
                        ╻┻━━━━
                        """;

        // Quelle = (0,0)
        Game game = new Game(strBoard, new Position(0,0), false, new FakeGUI());
        Board board = game.getBoard();

        assertFalse(board.isFieldSolved(board.getFilledPipes(new Position(0,0))));
        assertTrue(board.pipeWithOpenOpeningsExists());
    }


    /*
     * ----------------------------Tests für remove/add col/row
     *
     * Hier ist anzumerken, dass die Logik auch in der Lage ist die Reihen/Spalten
     * so weit zu entfernen, dass nur noch eine existiert. Somit wäre zwar
     * theoretisch die 2x2 Vorgabe verletzt, aber das diese Grenze nicht
     * verletzt wird, wird über die Steuerelemente (GUI)  sichergestellt. Soll das
     * Spiel nun in der Lage sein auch 1xY Felder zu erstellen (wobei Y für eine beliebige Zahl steht),
     * so muss nur das Steuerelement im Editormodus angepasst werden und nicht jede einzelne Methode.
     *
     * Das alle Spalten und Reihen entfernt werden, wurde verhindert, da dies unlogisch wäre
     * zu erlauben.
     *
     * Aus diesem Grund sind hier auch Tests zu sehen, die einem 15x15 Feld weitere Spalten/Reihen
     * hinzfügen, oder von einem 2x2 Feld Spalten/Reihen entfernen.
     */



    @Test
    public void testRemoveColumn_3x2field() {
        Game game = new Game(3, 2, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(3, board.getGameField().length);
        assertEquals(2, board.getGameField()[0].length);

        game.removeColFromGameField();

        assertEquals(2, board.getGameField().length);
    }


    @Test
    public void testRemoveRow_3x3field() {
        Game game = new Game(3, 3, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(3, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeRowFromGameField();

        assertEquals(2, board.getGameField()[0].length);
    }


    @Test
    public void testRemoveCol_2x3RemoveColTo1() {
        Game game = new Game(2, 3, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(2, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeColFromGameField();

        assertEquals(1, board.getGameField().length);
    }


    @Test
    public void testRemoveCol_2x3RemoveColTwice_should_only_remove_once() {
        Game game = new Game(2, 3, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(2, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeColFromGameField();

        assertEquals(1, board.getGameField().length);

        game.removeColFromGameField();
        game.removeColFromGameField();

        assertEquals(1, board.getGameField().length);
    }


    @Test
    public void testRemoveRow_3x3fieldMultipleTimes_should_only_remove_twice() {
        Game game = new Game(3, 3, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(3, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeRowFromGameField();

        assertEquals(2, board.getGameField()[0].length);

        game.removeRowFromGameField();

        assertEquals(1, board.getGameField()[0].length);

        game.removeRowFromGameField();
        game.removeRowFromGameField();
        game.removeRowFromGameField();
        game.removeRowFromGameField();

        assertEquals(1, board.getGameField()[0].length);
    }


    @Test
    public void testAddColumn_3x2field() {
        Game game = new Game(3, 2, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(3, board.getGameField().length);
        assertEquals(2, board.getGameField()[0].length);

        game.addColToGameField();

        assertEquals(4, board.getGameField().length);
    }


    @Test
    public void testAddRow_3x3field() {
        Game game = new Game(15, 3, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(15, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.addRowToGameField();

        assertEquals(4, board.getGameField()[0].length);
    }


    @Test
    public void testAddColumn_3x2field_over_16() {
        Game game = new Game(15, 2, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(15, board.getGameField().length);
        assertEquals(2, board.getGameField()[0].length);

        game.addColToGameField();

        assertEquals(16, board.getGameField().length);

        game.addColToGameField();

        assertEquals(17, board.getGameField().length);
    }


    @Test
    public void testAddRow_3x3field_over_16() {
        Game game = new Game(3, 15, 0, false, new FakeGUI(), true);
        Board board = game.getBoard();

        assertEquals(3, board.getGameField().length);
        assertEquals(15, board.getGameField()[0].length);

        game.addRowToGameField();

        assertEquals(16, board.getGameField()[0].length);

        game.addRowToGameField();

        assertEquals(17, board.getGameField()[0].length);
    }

}