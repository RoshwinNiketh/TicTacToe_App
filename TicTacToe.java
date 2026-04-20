/**
 * Tic-Tac-Toe Console Application
 * * Primary Learning Objective: Develop a console-based Tic-Tac-Toe game 
 * where a human plays against the computer. This application helps strengthen 
 * logical thinking, control flow, and modular programming.
 * @version 1.0
 */

public class TicTacToe {
    public static void main(String[] args) {
        // 1. 2D Array (Board Representation)
        // Creating a 3x3 grid using a 2D array of characters
        char[][] board = new char[3][3];

        // 2. Initialization Logic & 3. Nested Loops
        // Initializing the board with empty placeholders '-'
        for (int row = 0; row < 3; row++) {         // Outer loop: iterates through rows
            for (int col = 0; col < 3; col++) {     // Inner loop: iterates through columns
                board[row][col] = '-';
            }
        }

        // Displaying the board on the console
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("Initial Board:");
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                // Print each cell with a space for readability
                System.out.print(board[row][col] + " "); 
            }
            // Move to the next line after completing a row
            System.out.println(); 
        }
    }
}