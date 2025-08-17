package com.charithds.minesweeper.config;

import com.charithds.minesweeper.controller.ConsoleInputHandler;
import com.charithds.minesweeper.controller.GameController;
import com.charithds.minesweeper.controller.InputHandler;
import com.charithds.minesweeper.service.GameService;
import com.charithds.minesweeper.service.GameServiceImpl;
import com.charithds.minesweeper.view.ConsoleView;
import com.charithds.minesweeper.view.View;
import lombok.Getter;

public class DependencyManager {
    private static final DependencyManager instance = new DependencyManager();

    private GameService gameService;
    private View view;
    private InputHandler inputHandler;
    @Getter
    private GameController gameController;

    private DependencyManager() {
        // Private constructor to prevent instantiation
    }

    public static DependencyManager getInstance() {
        return instance;
    }

    public void init() {
        // Initialize dependencies
        this.view = new ConsoleView();
        this.gameService = new GameServiceImpl();
        this.inputHandler = new ConsoleInputHandler(System.in);
        this.gameController = new GameController(view, gameService, inputHandler);
    }

}
