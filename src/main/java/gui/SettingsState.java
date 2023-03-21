package gui;


/**
 * Dieser Rekord dient zum Speichern eines
 * Zustands der Einstellungen. So können die
 * aktuellen Einstellungen bei Öffnen des
 * Optionsmenüs gespeichert werden und nach dem
 * Anwenden mit den aktuellen verglichen werden.
 * Wird keine Änderung festgestellt, so muss
 * kein Neustart des Spiels durchgeführt werden.
 *
 * @author Yanik Recke
 *
 * @param numberCol - Anzahl der Spalten
 * @param numberRow - Anzahl der Reihen
 * @param overflow - Überlaufmodus ein/aus
 * @param animationSpeed - Animationsgeschwindigkeit
 * @param lang - Sprache
 * @param wallPercentage - Max. Anteil an Mauerstücken
 */
record SettingsState(int numberCol, int numberRow, boolean overflow, AnimationSpeed animationSpeed, Languages lang, double wallPercentage) {}
