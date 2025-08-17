package com.charithds.minesweeper.config;

import com.charithds.minesweeper.config.DependencyManager;
import com.charithds.minesweeper.controller.ConsoleInputHandler;
import com.charithds.minesweeper.controller.GameController;
import com.charithds.minesweeper.controller.InputHandler;
import com.charithds.minesweeper.service.GameService;
import com.charithds.minesweeper.service.GameServiceImpl;
import com.charithds.minesweeper.view.ConsoleView;
import com.charithds.minesweeper.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class DependencyManagerTest {

    private DependencyManager dependencyManager;

    @BeforeEach
    void setUp() {
        dependencyManager = DependencyManager.getInstance();
        resetDependencyManager();
    }

    @Test
    void init_ShouldInjectCorrectImplementations() throws Exception {
        dependencyManager.init();
        GameController controller = dependencyManager.getGameController();

        // Verify that interfaces are injected with correct implementations
        View injectedView = getInjectedView(controller);
        GameService injectedService = getInjectedGameService(controller);
        InputHandler injectedHandler = getInjectedInputHandler(controller);

        assertNotNull(injectedView, "View should be injected");
        assertNotNull(injectedService, "GameService should be injected");
        assertNotNull(injectedHandler, "InputHandler should be injected");

        // Verify correct implementations
        assertInstanceOf(ConsoleView.class, injectedView, "Should inject ConsoleView implementation");
        assertInstanceOf(GameServiceImpl.class, injectedService, "Should inject GameServiceImpl implementation");
        assertInstanceOf(ConsoleInputHandler.class, injectedHandler, "Should inject ConsoleInputHandler implementation");
    }

    // Helper methods
    private View getInjectedView(GameController controller) throws Exception {
        Field field = GameController.class.getDeclaredField("view");
        field.setAccessible(true);
        return (View) field.get(controller);
    }

    private GameService getInjectedGameService(GameController controller) throws Exception {
        Field field = GameController.class.getDeclaredField("gameService");
        field.setAccessible(true);
        return (GameService) field.get(controller);
    }

    private InputHandler getInjectedInputHandler(GameController controller) throws Exception {
        Field field = GameController.class.getDeclaredField("inputHandler");
        field.setAccessible(true);
        return (InputHandler) field.get(controller);
    }

    private void resetDependencyManager() {
        try {
            setPrivateField(dependencyManager, "gameService", null);
            setPrivateField(dependencyManager, "view", null);
            setPrivateField(dependencyManager, "gameController", null);
            setPrivateField(dependencyManager, "inputHandler", null);
        } catch (Exception e) {
            // Reset not critical for most tests
        }
    }

    private void setPrivateField(Object obj, String fieldName, Object value) throws Exception {
        Field field = obj.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(obj, value);
    }


}