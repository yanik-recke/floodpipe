package logic;

import java.util.*;

public class Solver {
    public static int combinations = 0;

    static Set<String> combs = new HashSet<>();

    public static void main(String[] args) {

//        String strBoard =
//                """
//                        ┗┻┻┻┻┻┻┻┻┻┻┻┻┻┗
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ━━━━━━━━━━━━━━━
//                        ┗┻┻┻┻┻┻┻┻┻┻┻┻┻┗
//                        """;


//        String strBoard =
//                """
//                        ┗┻┻┻┗
//                        ━━━━━
//                        ━━━━━
//                        ━━━━━
//                        ┗┻┻┻┗
//                        """;

        String strBoard = """
                ┓┏
                ┓┓
                """;

        String temp = """
                ┓┫┏
                ┃┏┳
                ┓┃┏
                """;

        Board board = new Board(strBoard, false);

        combinations = 0;
        solve(board);
        System.out.println(combinations);
    }

    public static void startSolving(Piece[][] gameField) {
        combinations = 0;
        Piece[][] temp = cloneField(gameField);
        Board board = new Board(temp, false);

        solve(board);
        System.out.println(combinations);
    }

    static Piece[][] cloneField(Piece[][] field) {
        Piece[][] result = new Piece[field.length][field[0].length];

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                result[x][y] = new Piece(field[x][y].getOpenings());
            }
        }

        return result;
    }

    public static void solve(Board board) {
        Piece[][] field = board.cloneField();
        List<Position> pipes = new ArrayList<>();

        for (int x = 0; x < field.length; x++) {
            for (int y = 0; y < field[x].length; y++) {
                pipes.add(new Position(x, y));
            }
        }

        int counter;

        Position pos = pipes.remove(0);
        counter = 0;
        List<Position> tempPipes = new ArrayList<>(pipes);
        HashSet<Position> setPositions = new HashSet<>();
        setPositions.add(pos);

        while(counter < 4) {
            counter++;

            rec(board, cloneField(field), tempPipes, pos, setPositions);
            combinations++;

            field[pos.getX()][pos.getY()].rotateRight(1);
            if (board.checkIfFieldIsSolved(new Position(0,0), field)) {
                combs.add(printField(field));
            }
        }
    }


    public static void rec(Board board, Piece[][] field, List<Position> positions, Position prevPos, Set<Position> setPositions) {
        int counter;
        List<Position> temp = new ArrayList<>(positions);
        Set<Position> set = new HashSet<>(setPositions);
        Iterator<Position> it = temp.listIterator();
        boolean isSolvable = true;

        while (it.hasNext()) {
            Position pos = it.next();

            if (field[pos.getX()][pos.getY()].getPieceType() != PieceType.WALL) {
                counter = 0;
                List<Position> tempPipes = new ArrayList<>(temp);
                tempPipes.remove(pos);

                while (counter < 3) {
                    field = field.clone();

                    // avoiding duplicates resulting because of line pipes
                    if (field[pos.getX()][pos.getY()].getPieceType() == PieceType.LINEPIPE) {
                        counter+=2;
                    }

                    counter++;

                    if (tempPipes.size() > 0 && !isFacingOutside(field, pos)
                            && isSolvable) {
                        rec(board, cloneField(field), tempPipes, pos, set);
                    }

                    combinations++;
                    field[pos.getX()][pos.getY()].rotateRight(1);

                    if ((isSolvable = isSolvable(field, set)) && board.checkIfFieldIsSolved(new Position(0, 0), field)) {
                        System.out.println(printField(field));
                    }

                    System.out.println(printField(field));
                    System.out.println("----");

                }
            }

            set.add(pos);
            it.remove();
        }
    }


    static boolean isFacingOutside(Piece[][] field, Position pos) {
        int x = pos.getX();
        int y = pos.getY();
        Piece piece = field[x][y];

        if (x == 0 && piece.getOpenings().contains(Opening.LEFT)) {
            return true;
        } else if (y == 0 && piece.getOpenings().contains(Opening.TOP)) {
            return true;
        } else if (x == field.length - 1 && piece.getOpenings().contains(Opening.RIGHT)) {
            return true;
        } else return y == field[x].length - 1 && piece.getOpenings().contains(Opening.DOWN);
    }


    static boolean isSolvable(Piece[][] field, Set<Position> setPositions) {

        for (Position pos : setPositions) {
            Position neighbour = hasOpenings(field, pos);
            if (neighbour != null) {
                if (!setPositions.contains(neighbour)) {
                    return false;
                }
            }
        }

        return true;
    }

    static boolean isNeighbour(Position pos, Position sndPos) {
        int x1 = pos.getX(), x2 = sndPos.getX();
        int y1 = pos.getY(), y2 = sndPos.getY();

        return (x1 - 1 == x2 || x1 + 1 == x2) && (y1 - 1 == x2 || y1 + 1 == y2);
    }

    static Position hasOpenings(Piece[][] field, Position pos) {
        int x = pos.getX();
        int y = pos.getY();

        Piece piece = field[x][y];

        int tempX;
        int tempY;

        for (Opening opening : piece.getOpenings()) {
            switch(opening) {
                case TOP -> {
                    tempX = x;
                    tempY = y - 1;
                }

                case RIGHT -> {
                    tempX = x + 1;
                    tempY = y;
                }

                case DOWN -> {
                    tempX = x;
                    tempY = y  + 1;
                }

                default -> {
                    tempX = x - 1;
                    tempY = y;
                }
            }

            if (tempX < 0 || tempY < 0 || tempX >= field.length || tempY >= field[tempX].length
            || (!field[tempX][tempY].getOpenings().contains(opening.getOppositeOpening()))) {
                return new Position(tempX, tempY);
            }
        }

        return null;
    }


    public static String printField(Piece[][] field) {
        StringBuilder temp = new StringBuilder();

        for (int y = 0; y < field[0].length; y++) {
            for (int x = 0; x < field.length; x++) {
                temp.append(field[x][y]);
            }
            temp.append("\n");
        }

        temp.delete(temp.length() - 1, temp.length());

        return temp.toString();
    }

}
