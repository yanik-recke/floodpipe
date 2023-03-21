package logic;

import org.junit.Test;

import static org.junit.Assert.assertTrue;


/**
 * Testklasse zum Testen der Funktionalitäten
 * der Hilfsmethoden.
 *
 * @author Yanik Recke
 */
public class HelpersTest {

    @Test
    public void testRandomGenerator(){
        int temp;
        for (int i = 0; i < 1000; i++) {
            temp = Helpers.generateRandomNumber(1000, 0);

            assertTrue(temp >= 0 && temp <= 1000);
        }
    }
}
