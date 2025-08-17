package com.charithds.minesweeper.controller;

import com.charithds.minesweeper.controller.ConsoleInputHandler;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleInputHandlerTest {

    @Test
    void takeGridSizeInput_shouldAcceptValidGridSize() {
        String simulatedInput = "4\n";
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        int size = inputHandler.takeGridSizeInput();
        assertEquals(4, size);
    }

    @Test
    void takeGridSizeInput_shouldRejectInvalidGridSize_thenAcceptValid() {
        String simulatedInput = "1\n27\n5\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        int size = inputHandler.takeGridSizeInput();
        assertEquals(5, size);
    }

    @Test
    void takeMinesInput_shouldAcceptValidMineCount() {
        String simulatedInput = "3\n";
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        int mines = inputHandler.takeMinesInput(5);
        assertEquals(3, mines);
    }

    @Test
    void takeMinesInput_shouldRejectInvalidMineCount_thenAcceptValid() {
        String simulatedInput = "0\n6\n2\n";
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        int mines = inputHandler.takeMinesInput(5);
        assertEquals(2, mines);
    }

    @Test
    void takeRevealInput_shouldAcceptValidCellInput() {
        String simulatedInput = "B2\n";
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        String cell = inputHandler.takeRevealInput(4);
        assertEquals("B2", cell);
    }

    @Test
    void takeRevealInput_shouldRejectInvalidCellInput_thenAcceptValid() {
        String simulatedInput = "Z9\nA0\nA1\n";
        var inputHandler = new ConsoleInputHandler(new ByteArrayInputStream(simulatedInput.getBytes()));
        String cell = inputHandler.takeRevealInput(4);
        assertEquals("A1", cell);
    }
}