/**
 * Tic-Tac-Toe Console Application
 * * Primary Learning Objective: Develop a console-based Tic-Tac-Toe game 
 * where a human plays against the computer. This application helps strengthen 
 * logical thinking, control flow, and modular programming.
 * @version 1.1 // Incremented to 1.1 for the new Coin Toss feature
 */

import java.util.Random;

public class TicTacToe {
    
    // Game State Variables
    static int currentPlayer;     
    static char player1Symbol;
    static char player2Symbol;
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        System.out.println("Welcome to Tic-Tac-Toe!\n");
        
        // Execute Use Case 2: Determine who goes first
        determineFirstPlayer();
        
        // Execute Use Case 1 (Placeholder for where you would call it)
        // initializeAndPrintBoard(); 
    }

    /**
     * Simulates a coin toss to decide who starts and assigns X/O symbols.
     */
    public static void determineFirstPlayer() {
        Random random = new Random();
        int toss = random.nextInt(2); // Generates 0 or 1

        System.out.println("Flipping the virtual coin...");

        if (toss == 0) {
            System.out.println("Player 1 won the toss and goes first!");
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            System.out.println("Player 2 won the toss and goes first!");
            currentPlayer = 2;
            player2Symbol = 'X'; 
            player1Symbol = 'O';
        }

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
        System.out.println("-----------------------------------");
    }
}