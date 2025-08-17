package com.charithds.minesweeper;

import com.charithds.minesweeper.config.DependencyManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DependencyManager dependencyManager = DependencyManager.getInstance();

        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            dependencyManager.init();
            dependencyManager.init();
            dependencyManager.getGameController().startGame();

            System.out.print("Press any key to play again or 'q' to quit: ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("q") || input.equals("quit")) {
                playAgain = false;
                System.out.println("Thanks for playing Minesweeper!");
            }
        }
        scanner.close();
    }

}