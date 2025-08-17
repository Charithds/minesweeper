package com.charithds.minesweeper.controller;

import com.charithds.minesweeper.config.GameParameters;
import com.charithds.minesweeper.service.GameService;
import com.charithds.minesweeper.view.View;

import java.util.Optional;

public class GameController {
    private final View view;
    private final GameService gameService;
    private final InputHandler inputHandler;

    public GameController(View view, GameService gameService, InputHandler inputHandler) {
        this.view = view;
        this.gameService = gameService;
        this.inputHandler = inputHandler;
    }

    public void startGame() {
        view.printWelcomeMessage();

        int size = inputHandler.takeGridSizeInput();
        int mines = inputHandler.takeMinesInput((int) (GameParameters.MAX_MINE_DENSITY * size * size));

        gameService.initiateGame(size, mines);

        view.printInitialMinefield(gameService.getCells());

        Optional<Boolean> winOutcome = Optional.empty();
        while (winOutcome.isEmpty()) {
            String revealLoc = inputHandler.takeRevealInput(size);
            winOutcome = gameService.revealCell(revealLoc);
            view.printUpdatedMinefield(gameService.getCells());
        }
        view.printGameFinished(winOutcome.get());
    }

}
