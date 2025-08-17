package com.charithds.minesweeper.controller;

import java.io.InputStream;
import java.util.Scanner;

public class ConsoleInputHandler implements InputHandler {

    private final Scanner scanner;
    
    public ConsoleInputHandler(InputStream inputStream) {
        scanner = new Scanner(inputStream);
    }

    @Override
    public int takeGridSizeInput() {
        int size;
        while (true) {
            System.out.print("Enter the size of the grid (e.g. 4 for a 4x4 grid): ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size >= 2 && size <= 26) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid grid size. Please enter a number between 2 and 26.");
        }
        return size;
    }

    @Override
    public int takeMinesInput(int maxMines) {

        int mines;
        while (true) {
            System.out.print("Enter the number of mines to place on the grid (maximum is 35% of the total squares): ");
            if (scanner.hasNextInt()) {
                mines = scanner.nextInt();
                if (mines >= 1 && mines <= maxMines) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid mine count. Please enter a number between 1 and " + maxMines + ".");
        }
        return mines;
    }

    @Override
    public String takeRevealInput(int gridSize) {
        String input;
        while (true) {
            System.out.print("Select a square to reveal (e.g. A1): ");
            input = scanner.next();
            if (isValidCellInput(input, gridSize)) {
                break;
            }
            System.out.println("Invalid cell input. Please use format like A1 and ensure it's within bounds.");
        }
        return input;
    }

    private boolean isValidCellInput(String input, int gridSize) {
        if (input == null || input.length() < 2) return false;
        char rowChar = Character.toUpperCase(input.charAt(0));
        if (rowChar < 'A' || rowChar >= 'A' + gridSize) return false;
        try {
            int col = Integer.parseInt(input.substring(1));
            if (col < 1 || col > gridSize) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }
}
