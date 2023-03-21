package logic;

/**
 * Klasse zur Auslagerung von
 * Hilfsmethoden, die von mehreren
 * Klassen verwendet werden, um eine
 * Dopplung zu vermeiden.
 *
 * @author Yanik Recke
 */
public class Helpers {

    /**
     * Generiert eine Zufallszahl zwischen (einschließlich) der ersten und
     * (einschließlich) der zweiten mitgegebenen Zahl.
     *
     * @param max - Obergrenze
     * @param min - Untergrenze
     * @return - eine Zufallszahl zwischen min und max
     */
    public static int generateRandomNumber(int max, int min){
        return (int) (Math.random() * (max - min + 1) + min);
    }

}
