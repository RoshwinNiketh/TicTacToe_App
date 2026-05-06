import java.util.Random;

/**
 * TicTacToe
 * UC7 allows the computer to make a random valid move
 * by reusing slot conversion and validation logic.
 */
public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = 'O';

    /**
     * Entry point of the program. Triggers the computer move.
     */
    public static void main(String[] args) {
        // We simulate a game where the center is already taken
        board[1][1] = 'X'; 
        
        System.out.println("Computer is making a move...");
        computerMove();
        
        // After computerMove finishes, one cell will be updated with 'O'
    }

    /**
     * Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {
        Random random = new Random();
        int slot;
        int row, col;
        boolean isValid = false;

        // 2. Loop Until Valid
        // This loop ensures the computer doesn't overwrite an existing move.
        do {
            // 1. Random Generation: Generate slot between 1 and 9
            slot = random.nextInt(9) + 1; 

            // Logic Reuse: Use the math from UC4
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            // Logic Reuse: Use the validation from UC5
            // (Assume isValidMove is defined in the class as in UC5)
            if (isValidMove(row, col)) {
                isValid = true;
            }
        } while (!isValid);

        // Logic Reuse: Once valid, place the symbol using UC6 logic
        placeMove(row, col, computerSymbol);
        System.out.println("Computer placed '" + computerSymbol + "' in slot " + slot);
    }

    // --- Helper methods from previous Use Cases ---
    
    static boolean isValidMove(int row, int col) {
        return board[row][col] == '-';
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}