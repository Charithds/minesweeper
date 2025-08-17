package com.charithds.minesweeper.service;

import com.charithds.minesweeper.model.Cell;
import com.charithds.minesweeper.model.MineField;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceImplTest {
    @Test
    void initiateGame_WithValidSizeAndMines_CreatesCorrectGridSize() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(5, 3);
        Cell[][] cells = service.getCells();
        MineField mineField = service.getMineField();
        assertEquals(25, mineField.getTotalCells());
        assertEquals(5, cells.length);
        assertEquals(5, cells[0].length);
        assertEquals(3, mineField.getMines());
        assertEquals(22, mineField.getNonMineCells());
    }

    @Test
    void initiateGame_WithValidSizeAndMines_CorrectNumberOfMinesPlaced() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(4, 2);
        Cell[][] cells = service.getCells();
        MineField mineField = service.getMineField();
        int mineCount = 0;
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isMine()) mineCount++;
            }
        }
        assertEquals(16, mineField.getTotalCells());
        assertEquals(2, mineCount);
        assertEquals(2, mineField.getMines());
        assertEquals(14, mineField.getNonMineCells());
    }

    @Test
    void revealCell_OnMine_ReturnsFalse() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(3, 1);
        Cell[][] cells = service.getCells();
        String mineLoc = null;
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (cells[i][j].isMine()) {
                    mineLoc = "" + (char)('A' + i) + (j + 1);
                }
            }
        }
        assertNotNull(mineLoc);
        Optional<Boolean> result = service.revealCell(mineLoc);
        assertTrue(result.isPresent());
        assertFalse(result.get());
    }

    @Test
    void revealCell_OnNonMineCell_ReturnsEmpty() {
        // This test checks if revealing a non-mine cell returns an empty Optional
        // when the game is not yet won.
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(3, 1);
        Cell[][] cells = service.getCells();
        String safeLoc = null;
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (!cells[i][j].isMine() && cells[i][j].getAdjacentMines() != 0) {
                    safeLoc = "" + (char)('A' + i) + (j + 1);
                    break;
                }
            }
        }
        assertNotNull(safeLoc);
        Optional<Boolean> result = service.revealCell(safeLoc);
        assertTrue(result.isEmpty());
    }

    @Test
    void revealCell_RevealAllNonMineCells_ReturnsTrue() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(2, 1);
        Cell[][] cells = service.getCells();
        // Reveal all non-mine cells
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (!cells[i][j].isMine()) {
                    String loc = "" + (char)('A' + i) + (j + 1);
                    Optional<Boolean> result = service.revealCell(loc);
                    // Only the last reveal should return true
                    if (i == cells.length - 1 && j == cells[i].length - 1) {
                        assertTrue(result.isPresent());
                        assertTrue(result.get());
                    }
                }
            }
        }
    }

    @Test
    void revealCell_InvalidLocation_ReturnsEmpty() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(3, 1);
        Optional<Boolean> result = service.revealCell("Z9");
        assertTrue(result.isEmpty());
    }

    @Test
    void floodFill_ZeroAdjacentMines_RevealsConnectedCells() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(3, 0); // No mines
        Optional<Boolean> result = service.revealCell("A1");
        assertTrue(result.isPresent());
        assertTrue(result.get());
        Cell[][] cells = service.getCells();
        int revealed = 0;
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isRevealed()) revealed++;
            }
        }
        assertEquals(9, revealed);
    }

    @Test
    void getCells_AfterInitiateGame_ReturnsNonNullGrid() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(2, 1);
        assertNotNull(service.getCells());
    }

    @Test
    void revealCell_RevealSameCellTwice_DoesNotIncreaseRevealedCount() {
        GameServiceImpl service = new GameServiceImpl();
        service.initiateGame(2, 1);
        Cell[][] cells = service.getCells();
        String safeLoc = null;
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (!cells[i][j].isMine()) {
                    safeLoc = "" + (char)('A' + i) + (j + 1);
                }
            }
        }
        assertNotNull(safeLoc);
        service.revealCell(safeLoc);
        int revealedBefore = 0;
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isRevealed()) revealedBefore++;
            }
        }
        service.revealCell(safeLoc);
        int revealedAfter = 0;
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isRevealed()) revealedAfter++;
            }
        }
        assertEquals(revealedBefore, revealedAfter);
    }

}