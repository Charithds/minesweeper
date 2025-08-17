package com.charithds.minesweeper.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MineField {
    private Cell[][] cells;
    private int totalCells;
    private int mines;
    private int nonMineCells;
    private int revealedCells;
}
