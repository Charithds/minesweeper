package com.charithds.minesweeper.service;

import com.charithds.minesweeper.config.GameParameters;
import com.charithds.minesweeper.model.Cell;
import com.charithds.minesweeper.model.MineField;

import java.util.Optional;
import java.util.Random;

public class GameServiceImpl implements GameService {
    private MineField mineField;

    @Override
    public void initiateGame(int size, int mines) {
        Cell[][] cells = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = new Cell(i, j, false, false, 0);
            }
        }

        placeMines(cells, mines);
        countAdjacentMines(cells);

        mineField = MineField.builder()
                .cells(cells)
                .mines(mines)
                .totalCells(size*size)
                .nonMineCells(size*size-mines)
                .revealedCells(0)
                .build();
    }

    private void placeMines(Cell[][] cells, int mines) {
        Random random = new Random();
        random.ints(0, cells.length * cells[0].length)
                .distinct()
                .limit(mines)
                .forEach(index -> {
                    int row = index / cells[0].length;
                    int col = index % cells[0].length;
                    cells[row][col].setMine(true);

                    if (GameParameters.DEBUG_MODE) {
                        System.out.println("[DEBUG] Placing mine at: " + (char) (row + 65) + (col + 1));
                    }
                });
    }

    private void countAdjacentMines(Cell[][] cells) {
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (cells[i][j].isMine()) {
                    continue;
                }
                int count = getAdjacentMineCount(cells, i, j);
                cells[i][j].setAdjacentMines(count);
            }
        }
    }

    private static int getAdjacentMineCount(Cell[][] cells, int i, int j) {
        int count = 0;
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                if (x == 0 && y == 0) continue;
                int newRow = i + x;
                int newCol = j + y;
                if (newRow >= 0 && newRow < cells.length && newCol >= 0 && newCol < cells[i].length) {
                    if (cells[newRow][newCol].isMine()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    @Override
    public Cell[][] getCells() {
        return mineField.getCells();
    }

    @Override
    public MineField getMineField() {
        return mineField;
    }

    @Override
    public Optional<Boolean> revealCell(String loc) {
        Cell[][] cells = mineField.getCells();
        int row = loc.charAt(0) - 'A';
        int col = Integer.parseInt(loc.substring(1)) - 1;

        if (row < 0 || row >= cells.length || col < 0 || col >= cells[0].length) {
            System.out.println("Invalid location. Please try again.");
            return Optional.empty();
        }

        var cell = cells[row][col];
        if (cell.isMine()) {
            cell.setRevealed(true);
            return Optional.of(false);
        }
        if (cell.getAdjacentMines() == 0) {
            int revealedCount = floodFill(cells, cell.getRow(), cell.getColumn());
            mineField.setRevealedCells(mineField.getRevealedCells() + revealedCount);
        } else {
            mineField.setRevealedCells(mineField.getRevealedCells() + 1);
            cell.setRevealed(true);
        }

        if (mineField.getRevealedCells() == mineField.getNonMineCells()) {
            return Optional.of(true);
        }
        return Optional.empty();
    }

    private int floodFill(Cell[][] cells, int row, int col) {
        if (row < 0 || row >= cells.length || col < 0 || col >= cells[0].length) {
            return 0; // Out of bounds
        }
        Cell cell = cells[row][col];
        if (cell.isRevealed() || cell.isMine()) {
            return 0; // Already revealed or is a mine
        }

        cell.setRevealed(true);
        int count = 1; // Count this cell
        if (cell.getAdjacentMines() == 0) {
            // Recursively reveal adjacent cells
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    if (x == 0 && y == 0) continue;
                    count += floodFill(cells, row + x, col + y);
                }
            }
        }
        return count;
    }


}
