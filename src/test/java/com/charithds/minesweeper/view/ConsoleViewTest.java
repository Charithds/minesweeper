package com.charithds.minesweeper.view;

import com.charithds.minesweeper.model.Cell;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleViewTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void printWelcomeMessage_WhenCalled_PrintsWelcomeText() {
        ConsoleView view = new ConsoleView();
        view.printWelcomeMessage();
        assertTrue(outContent.toString().contains("Welcome to the Minesweeper!"));
    }

    @Test
    void printInitialMinefield_WithUnrevealedCells_PrintsUnderscores() {
        ConsoleView view = new ConsoleView();
        Cell[][] cells = new Cell[2][2];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                cells[i][j] = new Cell(i, j, false, false, 0);
        view.printInitialMinefield(cells);
        String output = outContent.toString();
        assertTrue(output.contains("_ _ "));
    }

    @Test
    void printUpdatedMinefield_WithRevealedCells_PrintsAdjacentMineCount() {
        ConsoleView view = new ConsoleView();
        Cell[][] cells = new Cell[1][2];
        cells[0][0] = new Cell(0, 0, false, true, 1);
        cells[0][1] = new Cell(0, 1, false, false, 0);
        view.printUpdatedMinefield(cells);
        String output = outContent.toString();
        assertTrue(output.contains("1 _ "));
    }

    @Test
    void printGameFinished_WhenWin_PrintsWinMessage() {
        ConsoleView view = new ConsoleView();
        view.printGameFinished(true);
        assertTrue(outContent.toString().contains("Congratulations, you have won the game!"));
    }

    @Test
    void printGameFinished_WhenLose_PrintsLoseMessage() {
        ConsoleView view = new ConsoleView();
        view.printGameFinished(false);
        assertTrue(outContent.toString().contains("Oh no, you detonated a mine! Game over."));
    }
}