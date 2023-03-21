package logic;

import java.util.*;


/**
 * Klasse, die Öffnungen halten kann, ohne direkt
 * ein festgelegtes Piece zu sein. Diese Klasse wird vom
 * Algorithmus verwendet, da es unsicher wäre, der Piece Klasse
 * Methoden zum Verändern der Öffnungsanzahl zu geben. Dies könnte
 * zu Inkonsistenzen führen. Darum gibt es diese Klasse, in der Öffnungen
 * beliebig hinzugefügt und entfernt werden können. Am Ende des Algorithmus, also
 * wenn alle Öffnungen final gesetzt sind, können dann die entsprechenden Spielstücke
 * erstellt werden.
 *
 * @author Yanik Recke
 */
public class PrePiece {
    /** Liste der aktuellen Öffnungen, initial leer */
    private final List<Opening> openings = new ArrayList<>();


    /**
     * Methode, mit der Öffnungen zur Liste mit
     * den Öffnungen des PrePiece hinzugefügt werden
     * können.
     *
     * @param openings - Die hinzuzufügenden Öffnungen
     */
    void addOpenings(Opening ... openings){
        Collections.addAll(this.openings, openings);
    }


    /**
     * Getter für die Liste mit den aktuellen
     * Öffnungen des PrePiece.
     *
     * @return - die Liste mit den Öffnungen
     */
    List<Opening> getOpenings() {
        return this.openings;
    }


    /**
     * Methode, die die Anzahl der aktuell
     * vorhandenen Öffnungen wiedergibt.
     *
     * @return - die Größe der Liste mit den Öffnungen
     */
    int size(){
        return this.openings.size();
    }



    /**
     * Fügt die Öffnungen aus der Liste des PrePiece
     * in ein EnumSet. Wird verwendet, um am Ende des
     * Algorithmus leicht ein finales Piece zu erstellen.
     *
     * @return - EnumSet mit den aktuellen Öffnungen des PrePiece
     */
    EnumSet<Opening> getOpeningsAsEnumSet() {
        EnumSet<Opening> openingSet = EnumSet.noneOf(Opening.class);

        openingSet.addAll(this.openings);

        return openingSet;
    }


    /**
     * Versucht aus den schon vorhandenen und
     * den übergebenen Öffnungen ein Spielelement
     * des übergebenen Typs zu erstellen. Wenn
     * dies erfolgreich funktioniert hat, dann wird
     * "true" zurückgegeben.
     *
     * @param pieceType - Typ des zu erstellenden Spielstücks
     * @param openings - Öffnungen, die, zusätzlich zu den eigenen, verwendet werden dürfen
     * @return - true, wenn das Erstellen gelungen ist, false, wenn das Erstellen nicht möglich ist
     */
    boolean make(PieceType pieceType, Set<Opening> openings) {
        List<Opening> poolOfOpenings = new ArrayList<>(openings);
        poolOfOpenings.removeAll(this.openings);

        // Alle schon vorhandenen Öffnungen aus den möglichen Öffnungen entfernen
        for (Opening opening : this.getOpenings()) {
            poolOfOpenings.remove(opening);
        }

        return switch (pieceType) {
            case LINEPIPE -> makeToLinePipe(poolOfOpenings);
            case TPIPE -> makeToTPiece(poolOfOpenings);
            default -> makeToTurnPipe(poolOfOpenings);
        };
    }


    /**
     * Versucht mit den Öffnungen aus der übergebenen Liste
     * an Öffnungen ein T-Stück zu erstellen. Ist dies nicht
     * möglich, wird "false" zurückgegeben. Wenn es möglich ist, werden
     * die Öffnungen dem Stück direkt hinzugefügt, sodass es am Ende
     * die entsprechenden Öffnungen hat. Die Auswahl der hinzuzufügenden
     * Öffnungen geschieht zufällig.
     *
     * @param poolOfOpenings - Liste mit zur Verfügung stehenden Öffnungen
     * @return - true, wenn ein T Stück erstellt werden konnte, false, wenn nicht
     */
    private boolean makeToTPiece(List<Opening> poolOfOpenings) {
        switch (this.size()) {
            case 0 -> {
                if (poolOfOpenings.size() < 3) {
                    return false;
                } else{
                    while(this.size() < 3) {
                        this.addOpenings(poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                    }

                    return true;
                }
            }

            case 1 -> {
                if(poolOfOpenings.size() < 2) {
                    return false;
                } else{
                    while(this.size() < 3) {
                        this.addOpenings(poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                    }

                    return true;
                }
            }

            case 2 -> {
                if(poolOfOpenings.size() < 1) {
                    return false;
                } else {
                    while(this.size() < 3) {
                        this.addOpenings(poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                    }

                    return true;
                }
            }

            case 3 -> {
                return true;
            }

            default -> {
                return false;
            }
        }
    }



    /**
     * Versucht mit den Öffnungen aus der übergebenen Liste
     * an Öffnungen ein gerades Stück zu erstellen. Ist dies nicht
     * möglich, wird "false" zurückgegeben. Wenn es möglich ist, werden
     * die Öffnungen dem Stück direkt hinzugefügt, sodass es am Ende
     * die entsprechenden Öffnungen hat. Die Auswahl der hinzuzufügenden
     * Öffnungen geschieht zufällig.
     *
     * @param poolOfOpenings - Liste mit zur Verfügung stehenden Öffnungen
     * @return - true, wenn ein gerades Stück erstellt werden konnte, false, wenn nicht
     */
    private boolean makeToLinePipe(List<Opening> poolOfOpenings) {
        switch (this.size()) {
            case 0 -> {
                poolOfOpenings.removeIf(n -> (poolOfOpenings.contains(n.getOppositeOpening())));

                if(poolOfOpenings.size() < 2) {
                    return false;
                } else {
                    while (this.size() < 2) {
                        this.addOpenings(poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                    }

                    return true;
                }
            }

            case 1 -> {
                if(!poolOfOpenings.contains(this.getOpenings().get(0).getOppositeOpening())) {
                    return false;
                } else {
                    this.addOpenings(this.getOpenings().get(0).getOppositeOpening());

                    return true;
                }
            }

            case 2 -> {
                return this.getOpenings().get(0).getOppositeOpening().equals(this.getOpenings().get(1));
            }

            default -> {
                return false;
            }
        }
    }


    /**
     * Versucht mit den Öffnungen aus der übergebenen Liste
     * an Öffnungen ein Kurven Stück zu erstellen. Ist dies nicht
     * möglich, wird "false" zurückgegeben. Wenn es möglich ist, werden
     * die Öffnungen dem Stück direkt hinzugefügt, sodass es am Ende
     * die entsprechenden Öffnungen hat. Die Auswahl der hinzuzufügenden
     * Öffnungen geschieht zufällig.
     *
     * @param poolOfOpenings - Liste mit zur Verfügung stehenden Öffnungen
     * @return - true, wenn ein Kurven Stück erstellt werden konnte, false, wenn nicht
     */
    private boolean makeToTurnPipe(List<Opening> poolOfOpenings){
        switch(this.size()){
            case 0 -> {
                if(poolOfOpenings.size() < 2) {
                    return false;
                } else if (poolOfOpenings.size() == 2){
                    if(poolOfOpenings.contains(poolOfOpenings.get(0).getOppositeOpening())) {
                        return false;
                    } else {
                        do {
                            this.addOpenings(poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                        } while(this.size() < 2);

                        return true;
                    }
                }
                // Größe der möglichen Öffnungen ist > 2, also Kurve ist definitiv möglich
                else {
                    Opening opening;

                    while(this.size() < 2) {
                        opening = poolOfOpenings.remove(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0));

                        if(!this.getOpenings().contains(opening.getOppositeOpening())) {
                            this.addOpenings(opening);
                        }
                    }

                    return true;
                }
            }

            case 1 -> {
                poolOfOpenings.remove(this.getOpenings().get(0).getOppositeOpening());

                if(poolOfOpenings.size() < 1) {
                    return false;
                } else {
                    this.addOpenings(poolOfOpenings.get(Helpers.generateRandomNumber(poolOfOpenings.size() - 1, 0)));
                    return true;
                }
            }

            case 2 -> {
                return !this.getOpenings().contains(this.getOpenings().get(0).getOppositeOpening());
            }

            default -> {
                return false;
            }
        }
    }
}