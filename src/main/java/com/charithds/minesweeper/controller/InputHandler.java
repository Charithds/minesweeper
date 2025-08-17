package com.charithds.minesweeper.controller;

public interface InputHandler {
    int takeGridSizeInput();
    int takeMinesInput(int maxMines);
    String takeRevealInput(int gridSize);
}
