/**
 * TicTacToe
 * UC5 validates whether a move is inside the board boundaries
 * and whether the selected cell is empty.
 */
public class TicTacToe {

    // Simulating a fresh board
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    /**
     * Entry point of the program. Tests the validation logic
     * using sample row and column values.
     */
    public static void main(String[] args) {
        // Test 1: A normal valid move in the center
        System.out.println("Is move (1, 1) valid? " + isValidMove(1, 1)); // Expected: true
        
        // Test 2: Out of bounds move
        System.out.println("Is move (3, 0) valid? " + isValidMove(3, 0)); // Expected: false
        
        // Let's manually occupy a cell to test the "empty" check
        board[0][0] = 'X';
        
        // Test 3: Moving to an occupied cell
        System.out.println("Is move (0, 0) valid? " + isValidMove(0, 0)); // Expected: false
    }

    /**
     * Checks if the given row and column are within bounds
     * and if the target cell is empty.
     * Input: Row, Column
     * Output: true if valid, false otherwise.
     */
    static boolean isValidMove(int row, int col) {
        
        // 1. Boundary Checking & Defensive Programming
        // We must ensure the row and col are between 0 and 2. 
        // If they are less than 0 OR greater than 2, the move is invalid.
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false; 
        }
        
        // 2. Conditional Logic (Cell is Empty)
        // If we reach this line, we know the row and col are safe to use.
        // Now we check if the cell contains the empty placeholder '-'.
        if (board[row][col] == '-') {
            return true;  // The move is within bounds and the cell is empty
        } else {
            return false; // The cell is already taken by an 'X' or 'O'
        }
    }
}