package logic;


import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Testklasse zum Testen der
 * Funktionalitäten der Positionsklasse.
 *
 * @author Yanik Recke
 */
public class PositionTest {

    @Test
    public void testConstructor_withCoordinates_1_2() {
        Position pos = new Position(1, 2);

        assertEquals(1, pos.getX());
        assertEquals(2, pos.getY());
    }


    @Test
    public void testConstructor_withCoordinates_0_0() {
        Position pos = new Position(0,0);

        assertEquals(0, pos.getX());
        assertEquals(0, pos.getY());
    }


    @Test
    public void testConstructor_withNegativeCoordinates() {
        Position pos = new Position(-1, -1);

        assertEquals(-1, pos.getX());
        assertEquals(-1, pos.getY());
    }


    @Test
    public void testEqual_areEqual() {
        Position pos = new Position(1,1);
        Position otherPos = new Position(1,1);

        assertEquals(pos, otherPos);
        assertEquals(otherPos, pos);
    }


    @Test
    public void testEqual_areNotEqual() {
        Position pos = new Position(0,1);
        Position otherPos = new Position(1,1);

        assertNotEquals(pos, otherPos);
        assertNotEquals(otherPos, pos);
    }

    @Test
    public void testEqual_oneNull() {
        Position pos = new Position(0,1);

        assertNotEquals(pos, null);
    }


    @Test
    public void test_getTopNeighbour() {
        Position pos = new Position(0,0);

        assertEquals(new Position(0, -1), pos.getTopNeighbour());
    }


    @Test
    public void test_getRightNeighbour() {
        Position pos = new Position(0,0);

        assertEquals(new Position(1, 0), pos.getRightNeighbour());
    }


    @Test
    public void test_getDownNeighbour() {
        Position pos = new Position(0,0);

        assertEquals(new Position(0, 1), pos.getDownNeighbour());
    }


    @Test
    public void test_getLeftNeighbour() {
        Position pos = new Position(0,0);

        assertEquals(new Position(-1, 0), pos.getLeftNeighbour());
    }


    @Test
    public void test_getNeighbourToOpening_top() {
        Position pos = new Position(0, 0);

        assertEquals(new Position(0, - 1), pos.getNeighbourToOpening(Opening.TOP));
    }

    @Test
    public void test_getNeighbourToOpening_right() {
        Position pos = new Position(0,0);

        assertEquals(new Position(1, 0), pos.getNeighbourToOpening(Opening.RIGHT));
    }


    @Test
    public void test_getNeighbourToOpening_down() {
        Position pos = new Position(0,0);

        assertEquals(new Position(0, 1), pos.getNeighbourToOpening(Opening.DOWN));
    }


    @Test
    public void test_getNeighbourToOpening_left() {
        Position pos = new Position(0,0);

        assertEquals(new Position(-1, 0), pos.getNeighbourToOpening(Opening.LEFT));
    }


    @Test
    public void test_toString() {
        Position pos = new Position(0,0);

        assertEquals("0 | 0", pos.toString());
    }

}
