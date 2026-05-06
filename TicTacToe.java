/**
 * TicTacToe
 * UC10 checks whether the game has ended in a draw
 * by ensuring no empty cells remain on the board.
 */
public class TicTacToe {

    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Tests draw detection logic.
     */
    public static void main(String[] args) {
        // Example test case: If the board was initialized with '-', 
        // this will print false.
        System.out.println(isDraw());
    }

    /**
     * Traverses the board to check for any remaining empty cells.
     * Output: true if draw, false otherwise.
     */
    static boolean isDraw() {
        // Loop Traversal: Use nested loops to visit every cell
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                // Counting Logic: If any cell contains the placeholder '-', 
                // the board is not full yet.
                if (board[r][c] == '-') {
                    return false; // Not a draw
                }
            }
        }
        // Boolean Flags: If the loops finish without returning false, 
        // it means no '-' were found.
        return true; // It is a draw
    }
}