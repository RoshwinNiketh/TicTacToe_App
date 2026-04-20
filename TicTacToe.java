/**
 * Tic-Tac-Toe Console Application
 * Primary Learning Objective: Develop a console-based Tic-Tac-Toe game 
 * where a human plays against the computer. This application helps strengthen 
 * logical thinking, control flow, and modular programming.
 * @version 1.3 // Incremented for Index Conversion feature
 */

import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    
    // Game State Variables
    static int currentPlayer;     
    static char player1Symbol;
    static char player2Symbol;
    static char[][] board = new char[3][3];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic-Tac-Toe!\n");
        
        determineFirstPlayer();
        
        int chosenSlot = getUserInput();
        
        // Execute Use Case 4: Convert slot to indices
        int[] indices = convertSlotToIndices(chosenSlot);
        int row = indices[0];
        int col = indices[1];
        
        System.out.println("Slot " + chosenSlot + " maps to -> Row: " + row + ", Column: " + col);
    }

    /**
     * Method Creation & Mathematical Mapping
     * Converts a 1-9 slot number into a 2D array row and column.
     * Returns an array where index 0 is the row and index 1 is the column.
     */
    public static int[] convertSlotToIndices(int slot) {
        // Zero-based Indexing: Subtract 1 from the slot first
        int zeroIndexedSlot = slot - 1;
        
        // Division calculates the row
        int row = zeroIndexedSlot / 3;
        
        // Modulo calculates the column
        int col = zeroIndexedSlot % 3;
        
        return new int[]{row, col};
    }

    // ... (getUserInput and determineFirstPlayer methods remain exactly the same)
    public static int getUserInput() {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    public static void determineFirstPlayer() {
        Random random = new Random();
        if (random.nextInt(2) == 0) {
            currentPlayer = 1; player1Symbol = 'X'; player2Symbol = 'O';
        } else {
            currentPlayer = 2; player2Symbol = 'X'; player1Symbol = 'O';
        }
    }
}