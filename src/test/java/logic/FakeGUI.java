package logic;

import java.util.EnumSet;
import java.util.List;

public class FakeGUI implements GUIConnector {

    @Override
    public void rotatePieceRight(Position position, int count) {

    }

    @Override
    public void rotatePieceLeft(Position position, int count) {

    }

    @Override
    public void setIcon(PieceType type, EnumSet<Opening> openings, Position pos) {

    }


    @Override
    public void finishedGame() {

    }


    @Override
    public void refreshGUI(List<List<Position>> toFill) {

    }


    @Override
    public void setSourceImage(Position position) {

    }

    @Override
    public void removeSource(Position position) {

    }

    @Override
    public void clearPrevFilled() {

    }

}