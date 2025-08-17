package com.charithds.minesweeper.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Cell {
    private int row;
    private int column;
    private boolean isMine;
    private boolean isRevealed;
    private int adjacentMines;
}
