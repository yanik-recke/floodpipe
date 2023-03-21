package logic;


import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Testklasse zum Testen der
 * Funktionalitäten der Klasse
 * PrePieceTest.
 *
 * Probiert vor allem die möglichen Kombinationen von schon
 * eigens vorhandenen Öffnungen mit den übergebenen
 * möglichen Öffnungen.
 *
 * @author Yanik Recke
 */
public class PrePieceTest {

    @Test
    public void testMakeTPipe_fromZeroExistingOpenings(){
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.make(PieceType.TPIPE, possibleOpenings);
            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpenings_TOP(){
        Opening existingOpening = Opening.TOP;
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpening);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpening);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpening);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpening);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpenings_RIGHT(){
        Opening existingOpening = Opening.RIGHT;
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpening);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpening);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpening);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpening);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpenings_LEFT(){
        Opening existingOpening = Opening.LEFT;
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpening);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpening);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpening);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpening);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }

    @Test
    public void testMakeTPipe_fromOneExistingOpenings_DOWN(){
        Opening existingOpening = Opening.DOWN;
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpening);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpening);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpening);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpening);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_TOP_RIGHT(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP, Opening.RIGHT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_TOP_DOWN(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP, Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));


        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_TOP_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP, Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_RIGHT_DOWN(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN, Opening.RIGHT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_RIGHT_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT, Opening.RIGHT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromTwoExistingOpenings_DOWN_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN, Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTPipe_fromThreeExistingOpenings_alreadyIsTPipe(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP, Opening.RIGHT, Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TPIPE, possibleOpenings);

            /*
             * Wenn die Öffnungen aus dem PrePiece
             * verwendet werden, um ein endgültiges
             * Spielstück zu erstellen, sollte der entsprechende
             * Typ dabei resultieren.
             */
            assertEquals(PieceType.TPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpening_notPossible(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.LEFT, Opening.RIGHT));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TPIPE, possibleOpenings));
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpening_notPossible_TOP(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.DOWN, Opening.RIGHT));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TPIPE, possibleOpenings));
    }


    @Test
    public void testMakeTPipe_fromOneExistingOpening_notPossible_noPossibles(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>();

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TPIPE, possibleOpenings));
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_TOP(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TURNPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i <= 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TURNPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TURNPIPE, possibleOpenings);

            assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }

    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_RIGHT(){
        Opening[] existingOpenings = new Opening[]{Opening.RIGHT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TURNPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i <= 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TURNPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TURNPIPE, possibleOpenings);

            assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_DOWN(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TURNPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i <= 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TURNPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TURNPIPE, possibleOpenings);

            assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TURNPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i <= 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TURNPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TURNPIPE, possibleOpenings);

            assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertTrue(same < 10000);
    }


    @Test
    public void testMakeTurnPipe_isAlreadyTurnPipe(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT, Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.TURNPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.TURNPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.TURNPIPE, possibleOpenings);

            assertEquals(PieceType.TURNPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.TURNPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_notPossible_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.LEFT, Opening.RIGHT));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TURNPIPE, possibleOpenings));
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_notPossible_TOP(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.TOP, Opening.DOWN));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TURNPIPE, possibleOpenings));
    }


    @Test
    public void testMakeTurnPipe_fromOneExistingOpening_notPossible_emptyPossibles(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP};
        Set<Opening> possibleOpenings = new HashSet<>();

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.TURNPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.TURNPIPE, possibleOpenings));
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_TOP(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_DOWN(){
        Opening[] existingOpenings = new Opening[]{Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_RIGHT(){
        Opening[] existingOpenings = new Opening[]{Opening.RIGHT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_alreadyLinePipe(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP, Opening.DOWN};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_oneExistingOpening_alreadyLinePipe_RIGHT_LEFT(){
        Opening[] existingOpenings = new Opening[]{Opening.RIGHT, Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.values()));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertTrue(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertTrue(piece2.make(PieceType.LINEPIPE, possibleOpenings));

        /*
         * Wenn die Öffnungen aus dem PrePiece
         * verwendet werden, um ein endgültiges
         * Spielstück zu erstellen, sollte der entsprechende
         * Typ dabei resultieren.
         */
        assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
        assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

        /*
         * Um zu prüfen, ob wirklich zufällige T-Stücke entstehen,
         * werden 10000 mal zwei Stück erstellt und dann verglichen, ob
         * diese gleich sind. Wenn sie gleich sind, wird der Zähler
         * inkrementiert. Wenn am Ende der Zähler < 10000 ist, ist
         * sicher, dass immer unterschiedliche generiert werden.
         */
        int same = 0;
        for (int i = 0; i < 10000; i++) {
            piece = new PrePiece();
            piece.addOpenings(existingOpenings);
            piece.make(PieceType.LINEPIPE, possibleOpenings);
            piece2 = new PrePiece();
            piece2.addOpenings(existingOpenings);
            piece2.make(PieceType.LINEPIPE, possibleOpenings);

            assertEquals(PieceType.LINEPIPE, new Piece(piece.getOpeningsAsEnumSet()).getPieceType());
            assertEquals(PieceType.LINEPIPE, new Piece(piece2.getOpeningsAsEnumSet()).getPieceType());

            if (piece2.getOpenings().equals(piece.getOpenings())) {
                same++;
            }
        }

        assertEquals(10000, same);
    }


    @Test
    public void testMakeLinePipe_fromOneExistingOpening_notPossible(){
        Opening[] existingOpenings = new Opening[]{Opening.LEFT};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.LEFT, Opening.TOP, Opening.DOWN));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.LINEPIPE, possibleOpenings));
    }


    @Test
    public void testMakeLinePipe_fromOneExistingOpening_notPossible_TOP(){
        Opening[] existingOpenings = new Opening[]{Opening.TOP};
        Set<Opening> possibleOpenings = new HashSet<>(Arrays.asList(Opening.LEFT, Opening.TOP, Opening.RIGHT));

        PrePiece piece = new PrePiece();
        piece.addOpenings(existingOpenings);
        assertFalse(piece.make(PieceType.LINEPIPE, possibleOpenings));

        PrePiece piece2 = new PrePiece();
        piece2.addOpenings(existingOpenings);
        assertFalse(piece2.make(PieceType.LINEPIPE, possibleOpenings));
    }
}
