/**
 * TicTacToe
 * UC9 checks whether a player has won by examining
 * rows, columns, and diagonals.
 */
public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        // Manually setting a winning row for testing
        board[0][0] = 'X';
        board[0][1] = 'X';
        board[0][2] = 'X';

        // Entry point tests the win-check logic
        System.out.println("Has 'X' won? " + hasWon('X')); // Should print true
    }

    /**
     * Checks all possible winning patterns for the given symbol.
     * Input: Player symbol
     * Output: true if win detected.
     */
    static boolean hasWon(char symbol) {
        // 1. Loop-Based Checks for Rows and Columns
        for (int i = 0; i < 3; i++) {
            // Check Rows: Are all three cells in row 'i' the same symbol?
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            // Check Columns: Are all three cells in column 'i' the same symbol?
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        // 2. Logical Conditions for Diagonals
        // Left-to-Right Diagonal: (0,0), (1,1), (2,2)
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        // Right-to-Left Diagonal: (0,2), (1,1), (2,0)
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        // No winning pattern matched
        return false;
    }
}