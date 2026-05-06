/**
 * TicTacToe
 * UC8 controls the continuous game loop and alternates 
 * turns until the game ends.
 */
public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    /**
     * Entry point of the program. Demonstrates the structure
     * of a continuous game loop.
     */
    public static void main(String[] args) {
        
        System.out.println("--- Game Started ---");

        // 1. While Loop: Continues as long as the gameOver flag is false
        while (!gameOver) {
            
            // 2. Turn Switching Logic
            if (isHumanTurn) {
                System.out.println("\nYour Turn!");
                // (In a full app, you'd call getUserInput, convert, validate, and place)
                executeHumanMove(); 
            } else {
                System.out.println("\nComputer's Turn!");
                // (In a full app, you'd call computerMove)
                executeComputerMove();
            }

            // 3. Check for Win or Draw (Stop loop requirement)
            // After every move, check if the game state should change
            if (checkForWin() || checkForDraw()) {
                gameOver = true; // Setting the Game State Flag to true ends the loop
                System.out.println("Game Over!");
            } else {
                // Alternate turns if the game is still active
                isHumanTurn = !isHumanTurn; 
            }
        }
    }

    // --- Placeholders for Game Logic ---

    static void executeHumanMove() {
        // Logic from UC3, UC4, UC5, UC6 goes here
        System.out.println("[Human placed a symbol]");
    }

    static void executeComputerMove() {
        // Logic from UC7 goes here
        System.out.println("[Computer placed a symbol]");
    }

    static boolean checkForWin() {
        // Logic to check rows, columns, and diagonals
        return false; 
    }

    static boolean checkForDraw() {
        // Logic to check if the board is full with no winner
        return false;
    }
}