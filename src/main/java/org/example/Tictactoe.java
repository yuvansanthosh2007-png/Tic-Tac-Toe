package org.example;

import java.util.Scanner;

public class Tictactoe {


    public static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        int slot = -1;

        System.out.print("Enter a slot number (1-9): ");

        if (scanner.hasNextInt()) {
            slot = scanner.nextInt();
        } else {
            System.out.println("Invalid input! Please enter a number.");
            scanner.next();
        }

        return slot;
    }


    public static void main(String[] args) {
        int userSlot = getUserSlot();
        System.out.println("You selected slot: " + userSlot);
    }
}

