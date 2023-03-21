package logic;

import org.junit.Test;


import static org.junit.Assert.*;


/**
 * Tests zum Testen, ob der Algorithmus tatsächlich
 * ein gelöstes Spielfeld erstellt.
 *
 * @author Yanik Recke
 */
public class AlgorithmTest {


    /**
     * Prüft, ob der Algorithmus immer ein lösbares
     * Feld erstellt und das alle Spielstücke die
     * richtige Anzahl an Öffnungen haben.
     * -
     * Überlaufmodus aus.
     */
    @Test
    public void testAlgorithm100000Times(){
        boolean output = false;
        int colCount;
        int rowCount;
        int wallPercentage;

        int linePipeCounter = 0;
        int turnPipeCounter = 0;
        int wallCounter = 0;
        int tPipeCounter = 0;
        int deadEndCounter = 0;

        long total = 0L;

        for(int i = 0; i <= 100000; i++) {
            colCount = randomNumber(15, 2);
            rowCount = randomNumber(15, 2);
            wallPercentage = randomNumber(100, 0);


            total += (long) colCount * rowCount;

            Game game = new Game(colCount, rowCount, wallPercentage, false, new FakeGUI(), false);

            for (int x = 0; x < colCount; x++) {
                for (int y = 0; y < rowCount; y++) {
                    Piece piece = game.getBoard().getGameField()[x][y];

                    // Prüfen, ob jedes Piece die richtige Öffnungszahl hat
                    switch(game.getBoard().getGameField()[x][y].getPieceType()){
                        case LINEPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            linePipeCounter++;
                        }
                        case TURNPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            turnPipeCounter++;
                        }
                        case TPIPE -> {
                            assertEquals(3, piece.getOpenings().size());
                            tPipeCounter++;
                        }
                        case DEADENDPIPE -> {
                            assertEquals(1, piece.getOpenings().size());
                            deadEndCounter++;
                        }
                        case WALL -> {
                            assertEquals(1, piece.getOpenings().size());
                            wallCounter++;
                        }
                    }

                }
            }

            assertTrue(game.isGameOver(game.getBoard().getFilledPipes(game.getSource())));
        }

        if (output) {
            System.out.println("Without overflow:");
            System.out.println("Linepipes: " + linePipeCounter + " (" + ((double) linePipeCounter / total * 100) + ")"
                    + "\nT-Pipes: " + tPipeCounter + " (" + ((double) tPipeCounter / total * 100) + ")"
                    + "\nTurnpipes: " + turnPipeCounter + " (" + ((double) turnPipeCounter / total * 100) + ")"
                    + "\nWallcounter: " + wallCounter + " (" + ((double) wallCounter / total * 100) + ")"
                    + "\nDeadends: " + deadEndCounter + " (" + ((double) deadEndCounter / total * 100) + ")");
            System.out.println();
        }
    }


    /**
     * Prüft, ob der Algorithmus immer ein lösbares
     * Feld erstellt und das alle Spielstücke die
     * richtige Anzahl an Öffnungen haben.
     * -
     * Überlaufmodus ein.
     */
    @Test
    public void testAlgorithm100000Times_overflowEnabled(){
        boolean output = false;
        int colCount;
        int rowCount;
        int wallPercentage;

        int linePipeCounter = 0;
        int turnPipeCounter = 0;
        int wallCounter = 0;
        int tPipeCounter = 0;
        int deadEndCounter = 0;

        long total = 0L;

        for(int i = 0; i <= 100000; i++) {
            colCount = randomNumber(15, 2);
            rowCount = randomNumber(15, 2);
            wallPercentage = randomNumber(100, 0);

            total += (long) colCount * rowCount;

            Game game = new Game(colCount, rowCount, wallPercentage, true, new FakeGUI(), false);

            for (int x = 0; x < colCount; x++) {
                for (int y = 0; y < rowCount; y++) {
                    Piece piece = game.getBoard().getGameField()[x][y];

                    // Prüfen, ob jedes Piece die richtige Öffnungszahl hat
                    switch(game.getBoard().getGameField()[x][y].getPieceType()){
                        case LINEPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            linePipeCounter++;
                        }
                        case TURNPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            turnPipeCounter++;
                        }
                        case TPIPE -> {
                            assertEquals(3, piece.getOpenings().size());
                            tPipeCounter++;
                        }
                        case DEADENDPIPE -> {
                            assertEquals(1, piece.getOpenings().size());
                            deadEndCounter++;
                        }
                        case WALL -> {
                            assertEquals(1, piece.getOpenings().size());
                            wallCounter++;
                        }
                    }
                }
            }

            assertTrue(game.isGameOver(game.getBoard().getFilledPipes(game.getSource())));
        }

        if (output) {
            System.out.println("With overflow:");
            System.out.println("Linepipes: " + linePipeCounter + " (" + ((double) linePipeCounter / total * 100) + ")"
                    + "\nT-Pipes: " + tPipeCounter + " (" + ((double) tPipeCounter / total * 100) + ")"
                    + "\nTurnpipes: " + turnPipeCounter + " (" + ((double) turnPipeCounter / total * 100) + ")"
                    + "\nWallcounter: " + wallCounter + " (" + ((double) wallCounter / total * 100) + ")"
                    + "\nDeadends: " + deadEndCounter + " (" + ((double) deadEndCounter / total * 100) + ")");
            System.out.println();
        }
    }


    /**
     * Testet das Problem, dass es beim Überlaufmodus möglich ist,
     * dass in ungünstigen Situationen ein Nachbar zwei Öffnungen durch
     * einen anderen Nachbar erhält. Siehe Dokumentation.
     * --
     * Beispiel:
     * Wenn folgende Ausgangssituation besteht:
     * --
     * ┃╻
     * ┃┳
     * ┳┃
     * --
     * Und der Algorithmus an der Stelle (1|0) durch das Zufallsprinzip
     * berechnet, dass eine Öffnung nach links und nach rechts eingefügt wird, so
     * hätte die Position (0|0) vier Öffnungen.
     */
    @Test
    public void testOverflowAlgorithm_withVeryNarrowFields() {
        int colCount;
        int rowCount;

        boolean output = false;

        int linePipeCounter = 0;
        int turnPipeCounter = 0;
        int wallCounter = 0;
        int tPipeCounter = 0;
        int deadEndCounter = 0;

        long total = 0L;

        for (int i = 0; i <= 1000000; i++) {
            if (i <= 50000) {
                colCount = 2;
                rowCount = 5;
            } else {
                colCount = 5;
                rowCount = 2;
            }

            Game game = new Game(colCount, rowCount, 0, true, new FakeGUI(), false);
            total += (long) colCount * rowCount;

            for (int x = 0; x < colCount; x++) {
                for (int y = 0; y < rowCount; y++) {
                    Piece piece = game.getBoard().getGameField()[x][y];

                    // Prüfen, ob jedes Piece die richtige Öffnungszahl hat
                    switch(game.getBoard().getGameField()[x][y].getPieceType()){
                        case LINEPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            linePipeCounter++;
                        }
                        case TURNPIPE -> {
                            assertEquals(2, piece.getOpenings().size());
                            turnPipeCounter++;
                        }
                        case TPIPE -> {
                            assertEquals(3, piece.getOpenings().size());
                            tPipeCounter++;
                        }
                        case DEADENDPIPE -> {
                            assertEquals(1, piece.getOpenings().size());
                            deadEndCounter++;
                        }
                        case WALL -> {
                            assertEquals(1, piece.getOpenings().size());
                            wallCounter++;
                        }
                    }
                }
            }
        }

        if (output) {
            System.out.println("With overflow:");
            System.out.println("Linepipes: " + linePipeCounter + " (" + ((double) linePipeCounter / total * 100) + ")"
                    + "\nT-Pipes: " + tPipeCounter + " (" + ((double) tPipeCounter / total * 100) + ")"
                    + "\nTurnpipes: " + turnPipeCounter + " (" + ((double) turnPipeCounter / total * 100) + ")"
                    + "\nWallcounter: " + wallCounter + " (" + ((double) wallCounter / total * 100) + ")"
                    + "\nDeadends: " + deadEndCounter + " (" + ((double) deadEndCounter / total * 100) + ")");
            System.out.println();
        }
    }


    /**
     * Hilfsmethode zum Generieren einer Zufallszahl
     *
     * @param max - Obergrenze
     * @param min - Untergrenze
     * @return - Zufallszahl zwischen min und max
     */
    private int randomNumber(int max, int min){
        return (int) (Math.random() * (max - min + 1) + min);
    }

}
