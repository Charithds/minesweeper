package com.charithds.minesweeper.service;

import com.charithds.minesweeper.model.Cell;
import com.charithds.minesweeper.model.MineField;

import java.util.Optional;

public interface GameService {
    void initiateGame(int size, int mines);
    Cell[][] getCells();
    MineField getMineField();
    Optional<Boolean> revealCell(String loc);
}
