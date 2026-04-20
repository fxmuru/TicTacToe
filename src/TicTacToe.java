package org.example;
import java.util.Random;
public class TicTacToe {
    public static void main(String[] args) {
        Random random = new Random();
        int toss = random.nextInt(2);
        String player1, player2, currentPlayer;
        if (toss == 0) {
            player1 = "X";
            player2 = "O";
            currentPlayer = "Player 1 starts";
        } else {
            player1 = "O";
            player2 = "X";
            currentPlayer = "Player 2 starts";
        }
        System.out.println("Player 1: " + player1);
        System.out.println("Player 2: " + player2);
        System.out.println(currentPlayer);
    }
}