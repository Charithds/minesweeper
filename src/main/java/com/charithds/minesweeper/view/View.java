package com.charithds.minesweeper.view;

import com.charithds.minesweeper.model.Cell;

public interface View {
    void printWelcomeMessage();

    void printInitialMinefield(Cell[][] cells);

    void printUpdatedMinefield(Cell[][] cells);

    void printGameFinished(Boolean isWin);
}
