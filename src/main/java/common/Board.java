package common;

public class Board {

    public static final int SIZE = 50;
    public static final int ROWS = 5;
    public static final int COLUMNS = 10;

    public static CellType getCellType(int position) {
        return switch (position) {
            case 1 -> CellType.START;
            case 50 -> CellType.FINISH;
            case 6, 18, 32, 44 -> CellType.FORWARD;
            case 12, 25, 39 -> CellType.BACKWARD;
            case 15, 28, 46 -> CellType.SWAP;
            case 9, 22, 36 -> CellType.PUSH_BACK;
            case 7, 17, 31, 42 -> CellType.CARD;
            default -> CellType.NORMAL;
        };
    }
}
