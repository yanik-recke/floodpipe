package gui;


/**
 * Enum mit den verschiedenen Animationsgeschwindigkeiten.
 *
 * @author Yanik Recke
 */
public enum AnimationSpeed {
    SLOW(500, "Langsam", "SLOW"), MEDIUM(250, "Mittel", "MEDIUM"), FAST(80, "Schnell", "FAST");

    /** Die Geschwindigkeit, welche der entsprechende Enum einstellt */
    private final int delay;
    /** Der Name, der in der Benutzeroberfläche angezeigt wird. */
    private String displayName;
    /** Der Name, der aus der Einstellungsdatei ausgelesen, bzw. reingeschrieben wird */
    private final String settingsName;


    /**
     * Konstruktor, setzt die Geschwindigkeit, den
     * Namen und den Namen für die Einstellungen.
     *
     * @param delay - Geschwindigkeit
     * @param name - Name für Benutzeroberfläche
     * @param settingsName - Name für Einstellungsdatei
     */
    AnimationSpeed(int delay, String name, String settingsName) {
        this.delay = delay;
        this.displayName = name;
        this.settingsName = settingsName;
    }


    /**
     * Getter für den Namen, der auf der
     * Benutzeroberfläche angezeigt wird.
     *
     * @return - der entsprechende Name
     */
    String getDisplayName() {
        return displayName;
    }


    /**
     * Setter für den Namen, der
     * auf der Benutzeroberfläche angezeigt
     * wird.
     */
    void setDisplayName(String displayName) {
        this.displayName = displayName;
    }


    /**
     * Getter für den Namen, der
     * für die Einstellungsdatei relevant
     * ist.
     *
     * @return - der entsprechende Name
     */
    String getSettingsName(){
        return settingsName;
    }


    /**
     * Getter für die Geschwindigkeit.
     *
     * @return - die Geschwindigkeit
     */
    int getDelay(){
        return this.delay;
    }


    @Override
    public String toString() {
        return this.getDisplayName();
    }


    /**
     * Alternative zu "valueOf(String)".
     * -
     * vgl. <a href="https://stackoverflow.com/questions/9662170/override-valueof-and-tostring-in-java-enum">Replace valueOf() for Enums</a> (entnommen am 3.11.2022, um 14:30 Uhr)
     * -
     * valueOf() lässt sich nicht überschreiben. Überschreibt man aber die
     * toString() Methode eines Enums, wird bei valueOf(String) eine Exception
     * erzeugt.
     *
     * @param name - Der Name des zu "findenden" Enums
     * @return - der entsprechende Wert aus AnimationSpeed
     */
    static AnimationSpeed getEnum(String name) {
        AnimationSpeed speed = null;

        for (AnimationSpeed v : values()) {
            if (v.getDisplayName().equalsIgnoreCase(name) || v.getSettingsName().equalsIgnoreCase(name)) {
                speed = v;
            }
        }

        if (speed != null) {
            return speed;
        }

        throw new IllegalArgumentException();
    }

}