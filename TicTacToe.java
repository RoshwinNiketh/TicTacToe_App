/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 */
public class TicTacToe {

    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Places a sample move
     * and prints the updated cell value.
     */
    public static void main(String[] args) {
        // Assume the board was initialized with '-' in an earlier step
        board[0][0] = '-'; 

        // Placing a sample move
        placeMove(0, 0, 'X');
        
        // Verification: This should now print 'X'
        System.out.println("Value at (0,0): " + board[0][0]);
    }

    /**
     * Updates the board by placing the given symbol at
     * the specified row and column.
     * Input: Row, Column, Symbol
     * Hint: Assume the move is already validated.
     */
    static void placeMove(int row, int col, char symbol) {
        // Array Indexing: Access the specific row and column
        // State Update: Assign the player's symbol to that location
        board[row][col] = symbol;
    }
}