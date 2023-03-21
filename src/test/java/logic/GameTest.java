package logic;

import javafx.scene.input.MouseButton;
import org.junit.Test;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Diese Tests testen die Funktionalität der
 * Game-Klasse.
 *
 * @author Yanik Recke
 */
public class GameTest {


    /* ---------------------------------- Tests für userMove(Position, MouseButton) ---------------------------------- */
    @Test
    public void testUserMove_leftClickOLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(1,0), MouseButton.PRIMARY);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), game.getBoard().getGameField()[1][0].getOpenings());
    }


    @Test
    public void testUserMove_leftClickOnWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(0,0), MouseButton.PRIMARY);

        assertEquals(EnumSet.of(Opening.NONE), game.getBoard().getGameField()[0][0].getOpenings());
    }


    @Test
    public void testUserMove_leftClickOnTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(0,2), MouseButton.PRIMARY);

        assertEquals(EnumSet.of(Opening.TOP, Opening.LEFT), game.getBoard().getGameField()[0][2].getOpenings());
    }



    @Test
    public void testUserMove_leftClickOnTPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(2,0), MouseButton.PRIMARY);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN), game.getBoard().getGameField()[2][0].getOpenings());
    }


    @Test
    public void testUserMove_leftClickOnDeadEnd(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(1,1), MouseButton.PRIMARY);

        assertEquals(EnumSet.of(Opening.RIGHT), game.getBoard().getGameField()[1][1].getOpenings());
    }


    @Test
    public void testUserMove_rightClickOnLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(1,0), MouseButton.SECONDARY);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), game.getBoard().getGameField()[1][0].getOpenings());
    }



    @Test
    public void testUserMove_rightClickOnTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(0,2), MouseButton.SECONDARY);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.DOWN), game.getBoard().getGameField()[0][2].getOpenings());
    }



    @Test
    public void testUserMove_rightClickOnTPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(2,0), MouseButton.SECONDARY);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN, Opening.LEFT), game.getBoard().getGameField()[2][0].getOpenings());
    }

    @Test
    public void testUserMove_rightClickOnDeadEnd(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(1,1), MouseButton.SECONDARY);

        assertEquals(EnumSet.of(Opening.LEFT), game.getBoard().getGameField()[1][1].getOpenings());
    }


    @Test
    public void testUserMove_rightClickOnWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.userMove(new Position(0,0), MouseButton.SECONDARY);

        assertEquals(EnumSet.of(Opening.NONE), game.getBoard().getGameField()[0][0].getOpenings());
    }




    /* ---------------------------------- Tests für changePiece(Position, pieceType) ---------------------------------- */


    @Test
    public void testChangePiece_fromLinePipeToWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(2,0), false, new FakeGUI());

        game.changePiece(new Position(1,0), PieceType.WALL);

        assertEquals(PieceType.WALL, game.getBoard().getGameField()[1][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromLinePipeToTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(2,0), false, new FakeGUI());

        game.changePiece(new Position(1,0), PieceType.TURNPIPE);

        assertEquals(PieceType.TURNPIPE, game.getBoard().getGameField()[1][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromLinePipeToTPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(2,0), false, new FakeGUI());

        game.changePiece(new Position(1,0), PieceType.TPIPE);

        assertEquals(PieceType.TPIPE, game.getBoard().getGameField()[1][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromLinePipeToDeadEndPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(2,0), false, new FakeGUI());

        game.changePiece(new Position(1,0), PieceType.DEADENDPIPE);

        assertEquals(PieceType.DEADENDPIPE, game.getBoard().getGameField()[1][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromTurnPipeToWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,2), PieceType.WALL);

        assertEquals(PieceType.WALL, game.getBoard().getGameField()[0][2].getPieceType());
    }


    @Test
    public void testChangePiece_fromTurnPipeToLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,2), PieceType.LINEPIPE);

        assertEquals(PieceType.LINEPIPE, game.getBoard().getGameField()[1][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromTurnPipeToTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,2), PieceType.TURNPIPE);

        assertEquals(PieceType.TURNPIPE, game.getBoard().getGameField()[0][2].getPieceType());
    }


    @Test
    public void testChangePiece_fromTurnPipeToDeadEndPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,2), PieceType.DEADENDPIPE);

        assertEquals(PieceType.DEADENDPIPE, game.getBoard().getGameField()[0][2].getPieceType());
    }


    @Test
    public void testChangePiece_fromTPipeToWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(2,0), PieceType.WALL);

        assertEquals(PieceType.WALL, game.getBoard().getGameField()[2][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromTPipeToLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(2,0), PieceType.LINEPIPE);

        assertEquals(PieceType.LINEPIPE, game.getBoard().getGameField()[2][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromTPipeToTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(2,0), PieceType.TURNPIPE);

        assertEquals(PieceType.TURNPIPE, game.getBoard().getGameField()[2][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromTPipeToDeadEndPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(2,0), PieceType.DEADENDPIPE);

        assertEquals(PieceType.DEADENDPIPE, game.getBoard().getGameField()[2][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromDeadEndPipeToWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(1,1), PieceType.WALL);

        assertEquals(PieceType.WALL, game.getBoard().getGameField()[1][1].getPieceType());
    }


    @Test
    public void testChangePiece_fromDeadEndPipeToLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(1,1), PieceType.LINEPIPE);

        assertEquals(PieceType.LINEPIPE, game.getBoard().getGameField()[1][1].getPieceType());
    }


    @Test
    public void testChangePiece_fromDeadEndPipeToTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(1,1), PieceType.TURNPIPE);

        assertEquals(PieceType.TURNPIPE, game.getBoard().getGameField()[1][1].getPieceType());
    }


    @Test
    public void testChangePiece_fromDeadEndPipeToTPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(1,1), PieceType.TPIPE);

        assertEquals(PieceType.TPIPE, game.getBoard().getGameField()[1][1].getPieceType());
    }



    @Test
    public void testChangePiece_fromWallToLinePipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,0), PieceType.LINEPIPE);

        assertEquals(PieceType.LINEPIPE, game.getBoard().getGameField()[0][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromWallToTurnPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,0), PieceType.TURNPIPE);

        assertEquals(PieceType.TURNPIPE, game.getBoard().getGameField()[0][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromWallToTPipe(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,0), PieceType.TPIPE);

        assertEquals(PieceType.TPIPE, game.getBoard().getGameField()[0][0].getPieceType());
    }


    @Test
    public void testChangePiece_fromWallToDeadEnd(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(0,0), PieceType.DEADENDPIPE);

        assertEquals(PieceType.DEADENDPIPE, game.getBoard().getGameField()[0][0].getPieceType());
    }



    @Test
    public void testChangePiece_withSourceAsPieceBeingChanged(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changePiece(new Position(1,0), PieceType.DEADENDPIPE);

        assertEquals(PieceType.DEADENDPIPE, game.getBoard().getGameField()[1][0].getPieceType());
        assertFalse(game.sourceExists());
    }


    /* ---------------------------------- Tests für changeSource(Position) ---------------------------------- */


    @Test
    public void testChangeSource_validTarget(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changeSource(new Position(0,1));

        assertTrue(game.sourceExists());
        assertEquals(new Position(0,1), game.getSource());
    }


    @Test
    public void testChangeSource_targetIsSamePositionAsBefore(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changeSource(new Position(1,0));

        assertTrue(game.sourceExists());
        assertEquals(new Position(1,0), game.getSource());
    }


    @Test
    public void testChangeSource_targetIsWall(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        game.changeSource(new Position(0,0));

        assertTrue(game.sourceExists());
        assertNotEquals(new Position(0,0), game.getSource());
        assertEquals(new Position(1,0), game.getSource());
    }


    /* ---------------------------------- Tests für sourceExists() ---------------------------------- */


    @Test
    public void testSourceExists_sourceDoesExist(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(1,0), false, new FakeGUI());

        assertTrue(game.sourceExists());
    }



    @Test
    public void testSourceExists_sourceWasRemovedAfterColumnWasRemoved(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3,0), false, new FakeGUI());

        assertTrue(game.sourceExists());

        game.removeColFromGameField();

        assertFalse(game.sourceExists());
    }


    @Test
    public void testSourceExists_sourceWasRemovedAfterRowWasRemoved(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0,2), false, new FakeGUI());

        assertTrue(game.sourceExists());

        game.removeRowFromGameField();

        assertFalse(game.sourceExists());
    }


    @Test
    public void testSourceExists_sourceWasRemovedAfterAWallWasPlacedUponIt(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3,0), false, new FakeGUI());

        assertTrue(game.sourceExists());

        game.changePiece(new Position(3,0), PieceType.WALL);

        assertFalse(game.sourceExists());
    }


    @Test
    public void testSourceExists_sourceWasRemovedAfterAWPipeWasPlacedUponIt(){
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3,0), false, new FakeGUI());

        assertTrue(game.sourceExists());

        game.changePiece(new Position(3,0), PieceType.TPIPE);

        assertFalse(game.sourceExists());
    }


    /* ---------------------------------- Tests für isPositionOutOfBounds() ---------------------------------- */


    @Test
    public void testIsPositionOutOfBounds_positionIsValid_x0y0() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertFalse(game.isPositionOutOfBounds(4, 3, new Position(0, 0)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsValid_x2y0() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertFalse(game.isPositionOutOfBounds(4, 3, new Position(2, 0)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsValid_x2y2() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertFalse(game.isPositionOutOfBounds(4, 3, new Position(3, 0)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsValid_x0y2() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertFalse(game.isPositionOutOfBounds(4, 3, new Position(3, 0)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsInValid_x0y3() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertTrue(game.isPositionOutOfBounds(4, 3, new Position(0, 3)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsInValid_xNegative1y0() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertTrue(game.isPositionOutOfBounds(4, 3, new Position(-1, 0)));
    }


    @Test
    public void testIsPositionOutOfBounds_positionIsInValid_xNegative20y0() {
        String strBoard =
                """
                        x━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertTrue(game.isPositionOutOfBounds(4, 3, new Position(20, 0)));
    }


    /* ---------------------------------- Tests für changeSource() ---------------------------------- */
    @Test
    public void test_changeSource_validPos(){
        String strBoard =
                """
                        ━━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertEquals(game.getSource(), new Position(3, 0));
        game.changeSource(new Position(0, 0));
        assertNotEquals(game.getSource(), new Position(3,0));
        assertEquals(game.getSource(), new Position(0,0));
    }

    @Test
    public void test_changeSource_posAtBorder(){
        String strBoard =
                """
                        ━━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        assertEquals(game.getSource(), new Position(3, 0));
        game.changeSource(new Position(3, 2));
        assertNotEquals(game.getSource(), new Position(3,0));
        assertEquals(game.getSource(), new Position(3,2));
    }


    @Test
    public void test_changeSource_posAtBorderLeft(){
        String strBoard =
                """
                        ━━┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertEquals(game.getSource(), new Position(0, 0));
        game.changeSource(new Position(0, 2));
        assertNotEquals(game.getSource(), new Position(0,0));
        assertEquals(game.getSource(), new Position(0,2));
    }


    @Test
    public void test_changeSource_onWall(){
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());

        assertEquals(game.getSource(), new Position(0, 0));
        game.changeSource(new Position(1, 0));
        assertNotEquals(game.getSource(), new Position(1,0));
        assertEquals(game.getSource(), new Position(0,0));
    }


    /*
     * -------------- Tests für add/remove row/column allerdings für die Funktionalitäten
     * der Spielklasse
     *
     * Für Tests für die Funktionalitäten der Board Klasse, siehe "BoardTest"
     */

    @Test
    public void testRemoveColumn_4x3field_sourceGetsRemoved() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(3, 0), false, new FakeGUI());

        Board board = game.getBoard();

        assertEquals(4, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeColFromGameField();

        assertEquals(3, board.getGameField().length);

        assertFalse(game.sourceExists());
    }


    @Test
    public void testRemoveRow_4x3field_sourceGetsRemoved() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 2), false, new FakeGUI());

        Board board = game.getBoard();

        assertEquals(4, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeRowFromGameField();

        assertEquals(2, board.getGameField()[0].length);

        assertFalse(game.sourceExists());
    }


    @Test
    public void testRemoveRow_4x3field_sourceWouldBeRemovedButItsTheLastRow() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(2, 0), false, new FakeGUI());

        Board board = game.getBoard();

        assertEquals(4, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeRowFromGameField();
        assertEquals(2, board.getGameField()[0].length);

        game.removeRowFromGameField();
        assertEquals(1, board.getGameField()[0].length);

        game.removeRowFromGameField();
        assertEquals(1, board.getGameField()[0].length);

        assertTrue(game.sourceExists());
    }


    @Test
    public void testRemoveColumn_4x3field_sourceWouldBeRemovedButItsTheLastColumn() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 2), false, new FakeGUI());

        Board board = game.getBoard();

        assertEquals(4, board.getGameField().length);
        assertEquals(3, board.getGameField()[0].length);

        game.removeColFromGameField();
        assertEquals(3, board.getGameField().length);

        game.removeColFromGameField();
        assertEquals(2, board.getGameField().length);

        game.removeColFromGameField();
        assertEquals(1, board.getGameField().length);

        game.removeColFromGameField();
        assertEquals(1, board.getGameField().length);

        assertTrue(game.sourceExists());
    }


    @Test
    public void testFillField_withWalls() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 2), false, new FakeGUI());

        Board board = game.getBoard();
        Piece[][] field = board.getGameField();

        game.fillFieldWithWalls();

        for (Piece[] pieces : field) {
            for (Piece piece : pieces) {
                assertEquals(PieceType.WALL, piece.getPieceType());
            }
        }
    }


    @Test
    public void testSetOverflowMode() {
        String strBoard =
                """
                        ━x┳━
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        game.setOverflowMode(true);
        assertTrue(game.getBoard().isOverflowModeEnabled());
        assertTrue(game.isOverflowModeEnabled());

        List<List<Position>> filled = game.getFilledPipes();

        Piece[][] field = game.getBoard().getGameField();

        boolean contains = false;

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                if (field[x][y].getPieceType() != PieceType.WALL) {
                    for (List<Position> list : filled) {
                        if (list.contains(new Position(x, y))) {
                            contains = true;
                        }
                    }

                    assertTrue(contains);
                }

                contains = false;
            }
        }
    }


    @Test
    public void testChangeSource_withNoSourceExisting() {
        String strBoard =
                """
                        ━x┳╸
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 2), false, new FakeGUI());

        game.changePiece(new Position(0, 2), PieceType.WALL);
        assertFalse(game.sourceExists());
        game.changeSource(new Position(0,0));
    }


}