package org.example;

import java.util.Random;

public class Tictactoe {

    static char humanSymbol;
    static char computerSymbol;
    static boolean isHumanTurn;

    public static void main(String[] args) {


        tossToDecideFirstPlayer();


        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);

        if (isHumanTurn) {
            System.out.println("Human plays first.");
        } else {
            System.out.println("Computer plays first.");
        }
    }


    public static void tossToDecideFirstPlayer() {
        Random random = new Random();


        int toss = random.nextInt(2);

        if (toss == 0) {

            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {

            isHumanTurn = false;
            computerSymbol = 'X';
            humanSymbol = 'O';
        }
    }
}