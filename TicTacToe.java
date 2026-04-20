/**
 * Tic-Tac-Toe Console Application
 * Primary Learning Objective: Develop a console-based Tic-Tac-Toe game 
 * where a human plays against the computer. This application helps strengthen 
 * logical thinking, control flow, and modular programming.
 * @version 1.2 // Incremented for User Input feature
 */

import java.util.Random;
import java.util.Scanner; // Imported to handle user input

public class TicTacToe {
    
    // Game State Variables
    static int currentPlayer;     
    static char player1Symbol;
    static char player2Symbol;
    static char[][] board = new char[3][3];
    
    // Create a single Scanner instance for the entire application
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic-Tac-Toe!\n");
        
        determineFirstPlayer();
        
        // Execute Use Case 3: Get input from the user
        int chosenSlot = getUserInput();
        System.out.println("You selected slot: " + chosenSlot);
    }

    /**
     * Method Creation: Dedicated method for Use Case 3
     * Prompts the user for a slot number and returns the integer.
     */
    public static int getUserInput() {
        System.out.print("Enter a slot number (1-9): ");
        
        // User Input Handling: Reads the next integer typed by the user
        int slot = scanner.nextInt();
        
        // Return the slot value back to the main game logic
        return slot;
    }

    public static void determineFirstPlayer() {
        // ... (Logic from Use Case 2 remains exactly the same)
        Random random = new Random();
        int toss = random.nextInt(2);
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = 2;
            player2Symbol = 'X'; 
            player1Symbol = 'O';
        }
    }
}