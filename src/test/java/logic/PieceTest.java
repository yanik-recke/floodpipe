package logic;


import org.junit.Test;


import java.util.EnumSet;

import static org.junit.Assert.*;

/**
 * Diese Klasse dient dem Testen der Funktionalität der Pipes
 *
 * @author Yanik Recke
 */
public class PieceTest {


    // --------------------------Testen, ob die Pipes nach Erstellung die richtigen Piece-Types haben
    @Test
    public void typeTest_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        assertSame(PieceType.DEADENDPIPE, deadEndPipe.getPieceType());
    }

    @Test
    public void typeTest_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        assertSame(PieceType.LINEPIPE, linePipe.getPieceType());
    }

    @Test
    public void typeTest_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        assertSame(PieceType.TPIPE, tPipe.getPieceType());
    }

    @Test
    public void typeTest_TurnPipe(){
        Piece turnPipe = new Piece(PieceType.TURNPIPE);

        assertSame(PieceType.TURNPIPE, turnPipe.getPieceType());
    }


    // --------------------------Testen, ob die Pipes nach Erstellen über den EnumSet Konstruktor die richtigen Typen haben

    @Test
    public void constructorTest_LinePipe(){
        Piece linePipe = new Piece(EnumSet.of(Opening.TOP, Opening.DOWN));

        assertEquals(PieceType.LINEPIPE, linePipe.getPieceType());

        linePipe = new Piece(EnumSet.of(Opening.RIGHT, Opening.LEFT));

        assertEquals(PieceType.LINEPIPE, linePipe.getPieceType());
    }


    @Test
    public void constructorTest_TurnPipe(){
        Piece turnPipe = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT));
        assertEquals(PieceType.TURNPIPE, turnPipe.getPieceType());

        turnPipe = new Piece(EnumSet.of(Opening.TOP, Opening.LEFT));
        assertEquals(PieceType.TURNPIPE, turnPipe.getPieceType());

        turnPipe = new Piece(EnumSet.of(Opening.RIGHT, Opening.DOWN));
        assertEquals(PieceType.TURNPIPE, turnPipe.getPieceType());

        turnPipe = new Piece(EnumSet.of(Opening.DOWN, Opening.LEFT));
        assertEquals(PieceType.TURNPIPE, turnPipe.getPieceType());
    }


    @Test
    public void constructorTest_TPipe(){
        Piece tpipe = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN));
        assertEquals(PieceType.TPIPE, tpipe.getPieceType());

        tpipe = new Piece(EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT));
        assertEquals(PieceType.TPIPE, tpipe.getPieceType());

        tpipe = new Piece(EnumSet.of(Opening.TOP, Opening.DOWN, Opening.LEFT));
        assertEquals(PieceType.TPIPE, tpipe.getPieceType());

        tpipe = new Piece(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.LEFT));
        assertEquals(PieceType.TPIPE, tpipe.getPieceType());
    }


    @Test
    public void constructorTest_DeadEnd(){
        Piece deadEnd = new Piece(EnumSet.of(Opening.TOP));
        assertEquals(PieceType.DEADENDPIPE, deadEnd.getPieceType());

        deadEnd = new Piece(EnumSet.of(Opening.RIGHT));
        assertEquals(PieceType.DEADENDPIPE, deadEnd.getPieceType());

        deadEnd = new Piece(EnumSet.of(Opening.DOWN));
        assertEquals(PieceType.DEADENDPIPE, deadEnd.getPieceType());

        deadEnd = new Piece(EnumSet.of(Opening.LEFT));
        assertEquals(PieceType.DEADENDPIPE, deadEnd.getPieceType());
    }


    @Test
    public void constructorTest_Wall(){
        Piece wall = new Piece(EnumSet.of(Opening.NONE));
        assertEquals(PieceType.WALL, wall.getPieceType());

        wall = new Piece(EnumSet.noneOf(Opening.class));
        assertEquals(PieceType.WALL, wall.getPieceType());
    }


    // --------------------------Testen, ob die Pipes sich in die rechte Richtung drehen und die entsprechenden Öffnungen haben

    // DeadEnds:
    @Test
    public void rotateRightOnce_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateRight(1);

        assertEquals(EnumSet.of(Opening.RIGHT), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateRightTwice_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateRight(2);

        assertEquals(EnumSet.of(Opening.DOWN), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateRightThrice_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateRight(3);

        assertEquals(EnumSet.of(Opening.LEFT), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateRightFourTimes_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateRight(4);

        assertEquals(EnumSet.of(Opening.TOP), deadEndPipe.getOpenings());
    }


    // Lines:
    @Test
    public void rotateRightOnce_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateRight(1);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.LEFT), linePipe.getOpenings());
    }

    @Test
    public void rotateRightTwice_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateRight(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), linePipe.getOpenings());
    }

    @Test
    public void rotateRightThrice_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateRight(3);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.LEFT), linePipe.getOpenings());
    }

    @Test
    public void rotateRightFourTimes_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateRight(4);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), linePipe.getOpenings());
    }


    // TPipes:
    @Test
    public void rotateRightOnce_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateRight(1);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateRightTwice_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateRight(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateRightThrice_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateRight(3);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN), tPipe.getOpenings());
    }

    @Test
    public void rotateRightFourTimes_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateRight(4);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }


    // Turns:
    @Test
    public void rotateRightOnce_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateRight(1);

        assertEquals(EnumSet.of(Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateRightTwice_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateRight(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateRightThrice_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateRight(3);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT), tPipe.getOpenings());
    }

    @Test
    public void rotateRightFourTimes_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateRight(4);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.DOWN), tPipe.getOpenings());
    }



    // --------------------------Testen, ob die Pipes sich in die linke Richtung drehen und die entsprechenden Öffnungen haben

    // DeadEnds:
    @Test
    public void rotateLeftOnce_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateLeft(1);

        assertEquals(EnumSet.of(Opening.LEFT), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateLeftTwice_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateLeft(2);

        assertEquals(EnumSet.of(Opening.DOWN), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateLeftThrice_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateLeft(3);

        assertEquals(EnumSet.of(Opening.RIGHT), deadEndPipe.getOpenings());
    }

    @Test
    public void rotateLeftFourTimes_DeadEndPipe(){
        Piece deadEndPipe = new Piece(PieceType.DEADENDPIPE);

        deadEndPipe.rotateLeft(4);

        assertEquals(EnumSet.of(Opening.TOP), deadEndPipe.getOpenings());
    }


    // Lines:
    @Test
    public void rotateLeftOnce_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateLeft(1);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.LEFT), linePipe.getOpenings());
    }

    @Test
    public void rotateLeftTwice_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateLeft(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), linePipe.getOpenings());
    }

    @Test
    public void rotateLeftThrice_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateLeft(3);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.LEFT), linePipe.getOpenings());
    }

    @Test
    public void rotateLeftFourTimes_LinePipe(){
        Piece linePipe = new Piece(PieceType.LINEPIPE);

        linePipe.rotateLeft(4);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN), linePipe.getOpenings());
    }


    // TPipes:
    @Test
    public void rotateLeftOnce_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateLeft(1);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.DOWN), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftTwice_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateLeft(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftThrice_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateLeft(3);

        assertEquals(EnumSet.of(Opening.TOP, Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftFourTimes_TPipe(){
        Piece tPipe = new Piece(PieceType.TPIPE);

        tPipe.rotateLeft(4);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }


    // Turns:
    @Test
    public void rotateLeftOnce_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateLeft(1);

        assertEquals(EnumSet.of(Opening.TOP, Opening.RIGHT), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftTwice_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateLeft(2);

        assertEquals(EnumSet.of(Opening.TOP, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftThrice_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateLeft(3);

        assertEquals(EnumSet.of(Opening.DOWN, Opening.LEFT), tPipe.getOpenings());
    }

    @Test
    public void rotateLeftFourTimes_TurnPipe(){
        Piece tPipe = new Piece(PieceType.TURNPIPE);

        tPipe.rotateLeft(4);

        assertEquals(EnumSet.of(Opening.RIGHT, Opening.DOWN), tPipe.getOpenings());
    }

}