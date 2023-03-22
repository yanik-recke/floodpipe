package logic;

import java.util.Arrays;
import java.util.EnumSet;


/**
 * Klasse die ein Spielstück realisiert.
 *
 * @author Yanik Recke
 */
public class Piece {
    /** Typ des Spielstücks */
    private final PieceType pieceType;
    /** Menge der Öffnungsrichtungen des Spielstücks */
    protected EnumSet<Opening> openings;


    /**
     * Konstruktor, der ein Piece eines übergebenen Typs erstellt. Das
     * Spielstück wird in Standardausrichtung platziert.
     *
     * @param pieceType - den Type des Pieces
     */
    Piece(PieceType pieceType){
        this.pieceType = pieceType;

        switch(this.pieceType){
            case TPIPE -> this.openings = EnumSet.of(Opening.RIGHT, Opening.DOWN, Opening.LEFT);
            case LINEPIPE -> this.openings = EnumSet.of(Opening.TOP, Opening.DOWN);
            case TURNPIPE -> this.openings = EnumSet.of(Opening.RIGHT, Opening.DOWN);
            case DEADENDPIPE -> this.openings = EnumSet.of(Opening.TOP);

            // Mauer
            default -> this.openings = EnumSet.of(Opening.NONE);
        }
    }


    /**
     * Konstruktor, der ein EnumSet von Openings bekommt und
     * anhand dieser dann ein Piece des entsprechenden Typs erstellt.
     *
     * @param openings - die Öffnungen
     */
    Piece(EnumSet<Opening> openings){
        this.openings = openings.clone();

        if(this.openings.size() == 1 && !this.openings.contains(Opening.NONE)) {
            this.pieceType = PieceType.DEADENDPIPE;
        } else if(this.openings.size() == 1 && this.openings.contains(Opening.NONE)) {
            this.pieceType = PieceType.WALL;
        } else if(this.openings.size() == 3) {
            this.pieceType = PieceType.TPIPE;
        } else if (this.openings.size() == 2) {
            if(this.openings.equals(EnumSet.of(Opening.TOP, Opening.DOWN)) || this.openings.equals(EnumSet.of(Opening.RIGHT, Opening.LEFT))) {
                this.pieceType = PieceType.LINEPIPE;
            } else {
                this.pieceType = PieceType.TURNPIPE;
            }
        } else if (this.openings.size() == 0){
            this.pieceType = PieceType.WALL;
            this.openings.add(Opening.NONE);
        } else {
            throw new IllegalArgumentException("Aus den Öffnungen im übergebenen EnumSet konnte kein Spielstück erstellt werden.");
        }
    }


    /**
     * Gibt den Typen dieses Spielstücks wieder.
     *
     * @return - der Typ dieses Spielstücks
     */
    public PieceType getPieceType(){
        return this.pieceType;
    }


    /**
     * Getter für die Öffnungsrichtungen des Spielstücks.
     *
     * @return - EnumSet mit den Öffnungsrichtungen
     */
    public EnumSet<Opening> getOpenings() {
        return EnumSet.copyOf(this.openings);
    }


    /**
     * Rotiert das Spielstück um 90 Grad nach rechts und aktualisiert die Öffnungsrichtungen.
     *
     * @param count - die Anzahl wie oft rotiert werden soll
     */
    void rotateRight(int count){
        if(pieceType != PieceType.WALL) {
            EnumSet<Opening> newOpenings = EnumSet.noneOf(Opening.class);

            for (int i = 0; i < count; i++) {

                for (Opening opening : this.openings) {
                    // Neues Opening hinzufügen
                    newOpenings.add(opening.rotateRight());
                }

                this.openings = EnumSet.copyOf(newOpenings);
                newOpenings.clear();
            }
        }
    }


    /**
     * Rotiert das Spielstück um 90 Grad nach links und aktualisiert die Öffnungsrichtungen.
     *
     * @param count - die Anzahl wie oft rotiert werden soll
     */
    void rotateLeft(int count){
        if(pieceType != PieceType.WALL) {
            EnumSet<Opening> newOpenings = EnumSet.noneOf(Opening.class);

            for (int i = 0; i < count; i++) {
                for (Opening opening : openings) {
                    // Neues Opening hinzufügen
                    newOpenings.add(opening.rotateLeft());
                }

                this.openings = EnumSet.copyOf(newOpenings);
                newOpenings.clear();
            }
        }
    }


    /**
     * Zwei Pieces zählen als gleich, wenn sie vom selben Typ sind und sollten
     * sie Pipes sein, dieselben Öffnungen haben.
     *
     * @param obj - das zu vergleichende Objekt
     * @return - true, s.o., false, wenn s.o. nicht eintritt
     */
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Piece object){
             if(object.getPieceType() == PieceType.WALL) {
                 // Wenn das Piece eine Wall ist, dann nur gleich, wenn beide eine Wall sind
                 return this.pieceType == object.pieceType;
             } else {
                 // Wenn das Piece eine Pipe ist, Öffnungen prüfen
                 return this.openings.containsAll(object.openings);
             }
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        switch(this.getPieceType()) {

            case TPIPE -> {
                if (this.getOpenings().containsAll(Arrays.asList(Opening.TOP, Opening.RIGHT, Opening.DOWN))) {
                    return "┣";
                } else if (this.getOpenings().containsAll(Arrays.asList(Opening.TOP, Opening.RIGHT, Opening.LEFT))) {
                    return "┻";
                } else if (this.getOpenings().containsAll(Arrays.asList(Opening.RIGHT, Opening.DOWN, Opening.LEFT))) {
                    return "┳";
                } else {
                    return "┫";
                }
            }

            case TURNPIPE -> {
                if (this.getOpenings().containsAll(Arrays.asList(Opening.TOP, Opening.RIGHT))) {
                    return "┗";
                } else if (this.getOpenings().containsAll(Arrays.asList(Opening.RIGHT, Opening.DOWN))) {
                    return "┏";
                } else if (this.getOpenings().containsAll(Arrays.asList(Opening.DOWN, Opening.LEFT))) {
                    return "┓";
                } else {
                    return "┛";
                }
            }

            case LINEPIPE -> {
                if (this.getOpenings().containsAll(Arrays.asList(Opening.TOP, Opening.DOWN))) {
                    return "┃";
                } else {
                    return "━";
                }
            }

            case DEADENDPIPE -> {
                if (this.getOpenings().contains(Opening.TOP)) {
                    return "╹";
                } else if (this.getOpenings().contains(Opening.RIGHT)) {
                    return "╺";
                } else if (this.getOpenings().contains(Opening.DOWN)) {
                    return "╻";
                } else {
                    return "╸";
                }
            }

            default ->{
                return "x";
            }

        }
    }
}
