package logic;


/**
 * Enum mit den Öffnungen, die ein Rohr haben kann.
 *
 * @author Yanik Recke
 */
public enum Opening {
    TOP, RIGHT, DOWN, LEFT, NONE;

    /**
     * Gibt die entsprechende gegenüberliegende
     * Öffnung wieder.
     *
     * @return - die entsprechende gegenüberliegende Öffnung
     */
    Opening getOppositeOpening(){

        return switch (ordinal()) {
            case 0 -> DOWN;
            case 1 -> LEFT;
            case 2 -> TOP;
            case 3 -> RIGHT;
            default -> NONE;
        };

    }


    /**
     * Rotiert die Öffnung um 90 Grad nach rechts.
     * Aus einer TOP Öffnung würde ein RIGHT Öffnung werden, etc.
     *
     * @return - die neue Öffnung
     */
    Opening rotateRight(){

        return switch (ordinal()) {
            case 0 -> RIGHT;
            case 1 -> DOWN;
            case 2 -> LEFT;
            case 3 -> TOP;
            default -> NONE;
        };
    }


    /**
     * Rotiert die Öffnung um 90 Grad nach links.
     * Aus einer TOP Öffnung würde ein LEFT Öffnung werden, etc.
     *
     * @return - die neue Öffnung
     */
    Opening rotateLeft(){

        return switch (ordinal()) {
            case 0 -> LEFT;
            case 1 -> TOP;
            case 2 -> RIGHT;
            case 3 -> DOWN;
            default -> NONE;
        };

    }
}