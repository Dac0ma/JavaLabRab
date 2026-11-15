public class ThirdTask {
    private static int getCol(char c) {
        return c - 'a';
    }
    private static int getRow(char c) {
        return c - '1';
    }
    public static boolean isValidMove(String piece, String from, String to) {
        if (from == null || to == null || from.length() != 2 || to.length() != 2) {
            return false;
        }
        int col1 = getCol(from.charAt(0));
        int row1 = getRow(from.charAt(1));
        int col2 = getCol(to.charAt(0));
        int row2 = getRow(to.charAt(1));
        int diffCol = Math.abs(col1 - col2);
        int diffRow = Math.abs(row1 - row2);

        switch (piece.toLowerCase()) {
            case "слон": return diffCol == diffRow && diffCol != 0;
            case "ладья": return (diffCol == 0 && diffRow != 0) || (diffRow == 0 && diffCol != 0);
            case "ферзь":
                boolean isBishopMove = diffCol == diffRow && diffCol != 0;
                boolean isRookMove = (diffCol == 0 && diffRow != 0) || (diffRow == 0 && diffCol != 0);
                return isBishopMove || isRookMove;
            default:
                return false;
           }
        }
}
