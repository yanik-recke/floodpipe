package logic;

import org.junit.Test;

import static org.junit.Assert.*;

public class GameDataJSONTest {
    private static final int UPPER_BOUND_COL = 15;
    private static final int UPPER_BOUND_ROW = 15;
    private static final int LOWER_BOUND_COL = 2;
    private static final int LOWER_BOUND_ROW = 2;

    @Test
    public void test_validSource_withValidSource() {
        String strBoard =
                """
                        ━x┳━
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(game.getSource(),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        assertTrue(data.isSourceValid());

        assertTrue(data.isFieldValid(LOWER_BOUND_COL, UPPER_BOUND_COL, LOWER_BOUND_ROW, UPPER_BOUND_ROW));
    }


    @Test
    public void test_validSource_withInvalidSourceWhereItsOutOfBounds() {
        String strBoard =
                """
                        ━x┳━
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(new Position(-1,0),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        assertFalse(data.isSourceValid());
    }


    @Test
    public void test_validSource_withInvalidSourceWhereItsOutOfBoundsTooHigh() {
        String strBoard =
                """
                        ━x┳━
                        ┃╻┗┓
                        ┗┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(new Position(16,0),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        assertFalse(data.isSourceValid());
    }


    /*
     * Keine sprechende Benennung von Tests, da bloß verschiedene
     * Feldbelegungen getestet werden, die sonst keine weiteren
     * Besonderheiten aufweisen.
     */

    @Test
    public void test_convertGameFieldToPieceArray_version1() {
        String strBoard =
                """
                        ┓┃┃╹╹
                        ┳┃┃╹┃
                        ┳┃┃┃┓
                        ┳┃┳┃┓
                        ┏┃┳┃┓
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(game.getSource(),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        Piece[][] field = data.convertGameFieldToPieceArr();

        assertFalse(data.getIsOverflowEnabled());
        assertEquals(game.getSource(), data.getSource());

        assertEquals(field.length, game.getBoard().getGameField().length);
        assertEquals(field[0].length, game.getBoard().getGameField()[0].length);

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                assertEquals(game.getBoard().getGameField()[x][y], field[x][y]);
            }
        }

        assertTrue(data.isFieldValid(LOWER_BOUND_COL, UPPER_BOUND_COL, LOWER_BOUND_ROW, UPPER_BOUND_ROW));
    }


    @Test
    public void test_convertGameFieldToPieceArray_version2() {
        String strBoard =
                """
                        ┏━┳━━┓
                        ┃╻┗━━┛
                        ╻┻━━━━
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(game.getSource(),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        Piece[][] field = data.convertGameFieldToPieceArr();

        assertFalse(data.getIsOverflowEnabled());
        assertEquals(game.getSource(), data.getSource());

        assertEquals(field.length, game.getBoard().getGameField().length);
        assertEquals(field[0].length, game.getBoard().getGameField()[0].length);

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                assertEquals(game.getBoard().getGameField()[x][y], field[x][y]);
            }
        }

        assertTrue(data.isFieldValid(LOWER_BOUND_COL, UPPER_BOUND_COL, LOWER_BOUND_ROW, UPPER_BOUND_ROW));
    }


    @Test
    public void test_convertGameFieldToPieceArray_version3() {
        String strBoard =
                """
                        ┏┗┳╸
                        ┃╻┗┓
                        ╻┻━┛
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(game.getSource(),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        Piece[][] field = data.convertGameFieldToPieceArr();

        assertFalse(data.getIsOverflowEnabled());
        assertEquals(game.getSource(), data.getSource());

        assertEquals(field.length, game.getBoard().getGameField().length);
        assertEquals(field[0].length, game.getBoard().getGameField()[0].length);

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                assertEquals(game.getBoard().getGameField()[x][y], field[x][y]);
            }
        }

        assertTrue(data.isFieldValid(LOWER_BOUND_COL, UPPER_BOUND_COL, LOWER_BOUND_ROW, UPPER_BOUND_ROW));
    }


    @Test
    public void test_convertGameFieldToPieceArray_version4() {
        String strBoard =
                """
                        ┏━━━━━
                        ┻┻╺┳┳┳
                        ┳┳┳┳┳┳
                        """;

        Game game = new Game(strBoard, new Position(0, 0), false, new FakeGUI());
        GameDataJSON data = new GameDataJSON(game.getSource(),
                game.isOverflowModeEnabled(),
                game.getBoard().getGameField());

        Piece[][] field = data.convertGameFieldToPieceArr();

        assertFalse(data.getIsOverflowEnabled());
        assertEquals(game.getSource(), data.getSource());
        assertEquals(6, data.getColCount());
        assertEquals(3, data.getRowCount());


        assertEquals(field.length, game.getBoard().getGameField().length);
        assertEquals(field[0].length, game.getBoard().getGameField()[0].length);

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                assertEquals(game.getBoard().getGameField()[x][y], field[x][y]);
            }
        }

        assertTrue(data.isFieldValid(LOWER_BOUND_COL, UPPER_BOUND_COL, LOWER_BOUND_ROW, UPPER_BOUND_ROW));
    }


}
