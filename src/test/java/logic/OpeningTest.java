package logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;


/**
 * Testklasse zum Testen der
 * Funktionalitäten der Opening Enums.
 *
 * @author Yanik Recke
 */
public class OpeningTest {

    @Test
    public void test_oppositeOpenings_top(){
        Opening opening = Opening.TOP;

        assertEquals(Opening.DOWN, opening.getOppositeOpening());
    }


    @Test
    public void test_oppositeOpenings_right(){
        Opening opening = Opening.RIGHT;

        assertEquals(Opening.LEFT, opening.getOppositeOpening());
    }


    @Test
    public void test_oppositeOpenings_down(){
        Opening opening = Opening.DOWN;

        assertEquals(Opening.TOP, opening.getOppositeOpening());
    }


    @Test
    public void test_oppositeOpenings_LEFT(){
        Opening opening = Opening.LEFT;

        assertEquals(Opening.RIGHT, opening.getOppositeOpening());
    }


    @Test
    public void test_oppositeOpenings_none(){
        Opening opening = Opening.NONE;

        assertEquals(Opening.NONE, opening.getOppositeOpening());
    }


    @Test
    public void test_rotateTopRight(){
        Opening opening = Opening.TOP;

        assertEquals(Opening.RIGHT, opening.rotateRight());
    }


    @Test
    public void test_rotateRightRight(){
        Opening opening = Opening.RIGHT;

        assertEquals(Opening.DOWN, opening.rotateRight());
    }


    @Test
    public void test_rotateDownRight(){
        Opening opening = Opening.DOWN;

        assertEquals(Opening.LEFT, opening.rotateRight());
    }


    @Test
    public void test_rotateLeftRight(){
        Opening opening = Opening.LEFT;

        assertEquals(Opening.TOP, opening.rotateRight());
    }


    @Test
    public void test_rotateNoneRight(){
        Opening opening = Opening.NONE;

        assertEquals(Opening.NONE, opening.rotateRight());
    }


    @Test
    public void test_rotateTopLeft(){
        Opening opening = Opening.TOP;

        assertEquals(Opening.LEFT, opening.rotateLeft());
    }


    @Test
    public void test_rotateRightLeft(){
        Opening opening = Opening.RIGHT;

        assertEquals(Opening.TOP, opening.rotateLeft());
    }


    @Test
    public void test_rotateDownLeft(){
        Opening opening = Opening.DOWN;

        assertEquals(Opening.RIGHT, opening.rotateLeft());
    }


    @Test
    public void test_rotateLeftLeft(){
        Opening opening = Opening.LEFT;

        assertEquals(Opening.DOWN, opening.rotateLeft());
    }


    @Test
    public void test_rotateNoneLeft(){
        Opening opening = Opening.NONE;

        assertEquals(Opening.NONE, opening.rotateLeft());
    }

}
