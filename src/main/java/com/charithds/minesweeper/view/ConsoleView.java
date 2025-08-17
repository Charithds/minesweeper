package com.charithds.minesweeper.view;

import com.charithds.minesweeper.model.Cell;

public class ConsoleView implements View {

    @Override
    public void printWelcomeMessage() {
        System.out.println("Welcome to the Minesweeper!");
    }

    @Override
    public void printInitialMinefield(Cell[][] cells) {
        System.out.println("Here's your minefield:");
        printMinefield(cells);
    }

    private void printMinefield(Cell[][] cells) {
        for (int i = 0; i <= cells.length; i++) {
            if (i == 0) System.out.print("  ");
            else System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < cells.length; i++) {
            System.out.print((char)(i+65) + " ");
            for (int j = 0; j < cells[i].length; j++) {
                Cell cell = cells[i][j];
                if (cell.isRevealed() && !cell.isMine()) {
                    System.out.print(cell.getAdjacentMines() + " ");
                } else if (cell.isRevealed() && cell.isMine()) {
                    System.out.print("X ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }

    @Override
    public void printUpdatedMinefield(Cell[][] cells) {
        System.out.println("Here's your updated minefield:");
        printMinefield(cells);
    }

    @Override
    public void printGameFinished(Boolean isWin) {
        if (isWin) {
            System.out.println("Congratulations, you have won the game!");
        } else {
            System.out.println("Oh no, you detonated a mine! Game over.");
        }
    }
}
