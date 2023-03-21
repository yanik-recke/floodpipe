package gui;

/**
 * Enum mit den verschiedenen Sprachen.
 *
 * @author Yanik Recke
 */
public enum Languages {
    GERMAN("Deutsch", "DE"), ENGLISH("English", "US");

    /** Name, der auf der GUI angezeigt wird */
    private final String name;
    /** Name, der in der Einstellungsdatei verwendet wird */
    private final String settingsName;

    Languages(String name, String settingsName){
        this.name = name;
        this.settingsName = settingsName;
    }

    /**
     * Getter für den Namen, der auf der
     * Benutzeroberfläche angezeigt wird.
     *
     * @return - der entsprechende Name
     */
    String getDisplayName(){
        return name;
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


    @Override
    public String toString() {
        return this.getDisplayName();
    }


    /**
     * Alternative zu "valueOf(String)".
     * -
     * vgl. <a href="https://stackoverflow.com/questions/9662170/override-valueof-and-tostring-in-java-enum">Override valueOf() for Enums</a> (entnommen am 3.11.2022, um 14:30 Uhr)
     * -
     * valueOf() lässt sich nicht überschreiben. Überschreibt man aber die
     * toString() Methode eines Enums, wird bei valueOf(String) eine Exception
     * erzeugt.
     *
     * @param name - Der Name des zu "findenden" Enums
     * @return - der entsprechende Wert aus AnimationSpeed
     */
    static Languages getEnum(String name) {
        Languages lang = null;

        for(Languages v : values()) {
            if (v.getDisplayName().equalsIgnoreCase(name) || v.getSettingsName().equalsIgnoreCase(name)) {
                lang = v;
            }
        }

        if (lang != null) {
            return lang;
        }

        throw new IllegalArgumentException();
    }
}
