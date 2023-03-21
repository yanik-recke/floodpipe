package gui;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;


/**
 * Eine Helferklasse mit Klassenmethoden und Klassenvariablen.
 * Lädt, setzt und repariert die Einstellungen in der
 * "settings.properties" Datei.
 *
 * @author Yanik Recke
 */
public class SettingsHandler {
    /** Minimale Anzahl an Reihen */
    public final int MIN_ROW_COUNT = 2;
    /** Minimale Anzahl an Spalten */
    public final int MIN_COL_COUNT = 2;
    /** Maximale Anzahl an Reihen */
    public final int MAX_ROW_COUNT = 15;
    /** Maximale Anzahl an Spalten */
    public final int MAX_COL_COUNT = 15;

    /** Dateiname der Einstellungsdatei */
    private final String FILENAME_SETTINGS = "settings.properties";
    /** Name des Keys aus der Einstellungsdatei für die Anzahl der Spalten */
    private final String KEYNAME_COLCOUNT = "colCount";
    /** Name des Keys aus der Einstellungsdatei für die Anzahl der Reihen */
    private final String KEYNAME_ROWCOUNT = "rowCount";
    /** Name des Keys aus der Einstellungsdatei für den prozentualen Anteil der Mauerstücke */
    private final String KEYNAME_WALLPERCENTAGE = "wallPercentage";
    /** Name des Keys aus der Einstellungsdatei für die Ein- und Ausschaltung des Überlaufmodus */
    private final String KEYNAME_OVERFLOWMODE = "overflowMode";
    /** Name des Keys aus der Einstellungsdatei für die Sprache */
    private final String KEYNAME_LANGUAGE = "language";
    /** Name des Keys aus der Einstellungsdatei für die Animations-Geschwindigkeit */
    private final String KEYNAME_ANIMATIONSPEED = "animationSpeed";


    /** Die Anzahl der columns aus den Einstellungen (default=8) */
    private int colCount;
    /** Die Anzahl der rows aus den Einstellungen (default=8) */
    private int rowCount;
    /** Angabe, ob Überlaufmodus an oder aus ist (default=false) */
    private boolean overflowMode;
    /** Anteil der Mauern in Prozent */
    private int wallPercentage;
    /** Animationsgeschwindigkeit (default = Mittel) */
    private AnimationSpeed animationSpeed;
    /** Spracheinstellung (default = Deutsch) */
    private Languages language;
    /** Aktuelle Region, für die Spracheinstellung */
    private Locale locale;
    /** Bundle mit den Strings */
    private ResourceBundle messages;


    /**
     * Konstruktor für eine Instanz des SettingsHandlers.
     * Lädt die Einstellungen einmal.
     */
    SettingsHandler() {
        // Sprache am Anfang immer Deutsch
        this.locale = new Locale("de", "DE");
        this.messages = ResourceBundle.getBundle("locales.MessagesBundle", this.locale);

        loadSettings();
    }


    /**
     * Getter für das ResourceBundle mit den Strings der
     * entsprechenden Sprache.
     *
     * @return - das ResourceBundle mit den entsprechenden Strings
     */
    ResourceBundle getMessageBundle(){
        return this.messages;
    }


    /**
     * Setzt die "settings.properties" Datei auf die Standardwerte zurück, bzw. erstellt die settings Datei, falls es keine gibt
     */
    boolean resetSettingsFile(String resetMessage) {
        try {
            Properties settings = new Properties();

            int defaultCols = 8;
            int defaultRows = 8;
            int defaultWall = 10;
            boolean defaultOverflow = false;

            // Zurücksetzen der Einstellungsdatei auf Standard Werte
            settings.put(KEYNAME_COLCOUNT, Integer.toString(defaultCols));
            settings.put(KEYNAME_ROWCOUNT, Integer.toString(defaultRows));
            settings.put(KEYNAME_WALLPERCENTAGE, Integer.toString(defaultWall));
            settings.put(KEYNAME_ANIMATIONSPEED, AnimationSpeed.MEDIUM.getSettingsName());
            settings.put(KEYNAME_OVERFLOWMODE, Boolean.toString(defaultOverflow));
            settings.put(KEYNAME_LANGUAGE, Languages.GERMAN.getSettingsName());

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);
            settings.store(outputStream, messages.getString("info_settings_file"));

            outputStream.close();

            loadSettings();

            MessageBoxes.infoMessageBox(messages.getString("reset_success_content"), resetMessage,messages.getString("reset_success"));
            return true;

        } catch (IOException ex) {
            return false;
        }
    }


    /**
     * Lädt die Werte aus der "settings.properties" Datei und speichert sie so,
     * dass andere Instanzen darauf zugreifen können.
     */
    void loadSettings() {

        // Falls noch keine Settingsdatei vorhanden ist, oder sie gelöscht wurde, wird eine neue erstellt
        File f = new File(FILENAME_SETTINGS);
        if (!f.exists()) {
            resetSettingsFile(messages.getString("settings_file_404"));
        }

        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);
            inputStream.close();

            this.colCount = Integer.parseInt(settings.get(KEYNAME_COLCOUNT).toString());
            this.rowCount = Integer.parseInt(settings.get(KEYNAME_ROWCOUNT).toString());
            this.overflowMode = Boolean.parseBoolean(settings.get(KEYNAME_OVERFLOWMODE).toString());
            this.wallPercentage = Integer.parseInt(settings.get(KEYNAME_WALLPERCENTAGE).toString());
            this.animationSpeed = AnimationSpeed.getEnum(settings.get(KEYNAME_ANIMATIONSPEED).toString());

            this.language = Languages.getEnum(settings.get(KEYNAME_LANGUAGE).toString());

            if (this.language == Languages.GERMAN) {
                this.locale = new Locale("de", "DE");
            } else {
                this.locale = new Locale("en", "US");
            }

            this.messages = ResourceBundle.getBundle("locales.MessagesBundle", this.locale);

            AnimationSpeed.SLOW.setDisplayName(messages.getString("anim_speed_slow"));
            AnimationSpeed.MEDIUM.setDisplayName(messages.getString("anim_speed_medium"));
            AnimationSpeed.FAST.setDisplayName(messages.getString("anim_speed_fast"));

            // Falls ungültige Werte in der settings.properties Datei stehen
            if (this.colCount < MIN_COL_COUNT || this.colCount > MAX_COL_COUNT || this.rowCount < MIN_COL_COUNT || this.rowCount > MAX_ROW_COUNT) {
                resetSettingsFile(messages.getString("settings_file_402"));
            }
        } catch (Exception ex) {
            resetSettingsFile(messages.getString("settings_file_401"));
        }
    }


    /**
     * Schreibt die übergebenen Werte in die
     * settings.properties Datei und lädt sie
     * danach.
     *
     * @param rowCount - Anzahl der Rows
     * @param colCount - Anzahl der Columns
     * @param overflowMode - Ob der Überlaufmodus ein- oder ausgeschaltet ist
     * @param wallPercentage - prozentualer Anteil der Mauerstücke
     */
    void setAll(int rowCount, int colCount, boolean overflowMode, int wallPercentage, Languages lang){
        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);

            settings.setProperty(KEYNAME_ROWCOUNT, Integer.valueOf(rowCount).toString());
            settings.setProperty(KEYNAME_COLCOUNT, Integer.valueOf(colCount).toString());
            settings.setProperty(KEYNAME_OVERFLOWMODE, Boolean.valueOf(overflowMode).toString());
            settings.setProperty(KEYNAME_WALLPERCENTAGE, Integer.valueOf(wallPercentage).toString());
            settings.setProperty(KEYNAME_LANGUAGE, lang.getSettingsName());
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);

            settings.store(outputStream, messages.getString("info_settings_file"));
            outputStream.close();
        } catch (IOException ex) {
            resetSettingsFile(messages.getString("settings_file_401"));
        }

        // Aktualisieren
        loadSettings();
    }



    /**
     * Setzt die Animationsgeschwindigkeit in der Einstellungsdatei
     *
     * @param animationSpeed - slow, medium oder fast
     */
    void setAnimationSpeed(AnimationSpeed animationSpeed) {
        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);

            settings.setProperty(KEYNAME_ANIMATIONSPEED, animationSpeed.getSettingsName());
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);

            settings.store(outputStream, messages.getString("info_settings_file"));
            outputStream.close();
        } catch (IOException ex) {
            resetSettingsFile(messages.getString("settings_file_401"));
        }

        // Aktualisieren
        loadSettings();
    }


    /**
     * Verändert die Einstellungen für die Anzahl
     * der Reihenanzahl.
     *
     * @param rowCount - Anzahl der Reihen
     */
    void setRowCount(int rowCount) {
        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);

            settings.setProperty(KEYNAME_ROWCOUNT, Integer.valueOf(rowCount).toString());
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);

            settings.store(outputStream, messages.getString("info_settings_file"));
            outputStream.close();
        } catch (IOException ex)           {
            resetSettingsFile(messages.getString("settings_file_401"));
        }

        // Aktualisieren
        loadSettings();
    }


    /**
     * Verändert die Anzahl der Spalten.
     *
     * @param colCount - Anzahl der Spalten
     */
    void setColCount(int colCount) {
        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);

            settings.setProperty(KEYNAME_COLCOUNT, Integer.valueOf(colCount).toString());
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);

            settings.store(outputStream, messages.getString("info_settings_file"));
            outputStream.close();
        } catch (IOException ex) {
            resetSettingsFile(messages.getString("settings_file_401"));
        }

        // Aktualisieren
        loadSettings();
    }


    /**
     * Getter für die Anzahl der Columns
     *
     * @return - Anzahl der Columns
     */
    int getColCount() {
        return this.colCount;
    }

    /**
     * Getter für die Anzahl der Rows
     *
     * @return - Anzahl der Rows
     */
    int getRowCount() {
        return this.rowCount;
    }

    /**
     * Verändert die Einstellung des Überlaufmodus.
     *
     * @param overflowMode - Ob der Überlaufmodus ein- oder ausgeschaltet ist
     */
    void setOverflowMode(boolean overflowMode) {
        try {
            Properties settings = new Properties();

            FileInputStream inputStream = new FileInputStream(FILENAME_SETTINGS);
            settings.load(inputStream);

            settings.setProperty(KEYNAME_OVERFLOWMODE, Boolean.toString(overflowMode));
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream(FILENAME_SETTINGS);

            settings.store(outputStream, messages.getString("info_settings_file"));
            outputStream.close();
        } catch (IOException ex) {
            resetSettingsFile(messages.getString("settings_file_401"));
        }

        // Aktualisieren
        loadSettings();
    }


    /**
     * Getter für die Angabe, ob der Überlaufmodus ein-
     * oder ausgeschaltet ist
     *
     * @return - true, wenn Überlaufmodus eingeschaltet ist, false, wenn nicht
     */
    boolean overflowMode() {
        return this.overflowMode;
    }


    /**
     * Getter für den prozentualen Anteil der Mauerstücke
     *
     * @return - Prozentualer Anteil der Mauerstücke
     */
    int getWallPercentage() {
        return this.wallPercentage;
    }


    /**
     * Getter für die Animationsgeschwindigkeit
     *
     * @return - Langsam, Mittel oder Schnell
     */
    AnimationSpeed getAnimationSpeed() {
        return this.animationSpeed;
    }


    /**
     * Getter für die Sprache
     *
     * @return - Deutsch oder Englisch
     */
    Languages getLanguage() {
        return this.language;
    }


    /**
     * Prüft, ob die Einstellungsdatei
     * existiert.
     *
     * @return - true, wenn die Einstellungsdatei existiert, false, wenn nicht
     */
    boolean doesSettingsFileExist() {
        File f = new File(FILENAME_SETTINGS);

        return f.exists();
    }

}