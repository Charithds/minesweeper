package com.charithds.minesweeper.controller;

import com.charithds.minesweeper.controller.GameController;
import com.charithds.minesweeper.controller.InputHandler;
import com.charithds.minesweeper.model.Cell;
import com.charithds.minesweeper.service.GameService;
import com.charithds.minesweeper.view.View;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class GameControllerTest {
    @Test
    void startGame_WithWinFlow_CallsViewPrintGameFinishedWithTrue() {
        View view = mock(View.class);
        GameService service = mock(GameService.class);
        InputHandler inputHandler = mock(InputHandler.class);

        when(inputHandler.takeGridSizeInput()).thenReturn(2);
        when(inputHandler.takeMinesInput(2)).thenReturn(1);
        when(service.getCells()).thenReturn(new Cell[2][2]);
        when(service.revealCell(anyString()))
                .thenReturn(Optional.empty())
                .thenReturn(Optional.of(true));
        when(inputHandler.takeRevealInput(2)).thenReturn("A1", "A2");

        GameController controller = new GameController(view, service, inputHandler);
        controller.startGame();

        verify(view).printWelcomeMessage();
        verify(view, times(1)).printInitialMinefield(any());
        verify(view, atLeastOnce()).printUpdatedMinefield(any());
        verify(view).printGameFinished(true);
    }

    @Test
    void startGame_WithLoseFlow_CallsViewPrintGameFinishedWithFalse() {
        View view = mock(View.class);
        GameService service = mock(GameService.class);
        InputHandler inputHandler = mock(InputHandler.class);

        when(inputHandler.takeGridSizeInput()).thenReturn(2);
        when(inputHandler.takeMinesInput(2)).thenReturn(1);
        when(service.getCells()).thenReturn(new Cell[2][2]);
        when(service.revealCell(anyString()))
                .thenReturn(Optional.of(false));
        when(inputHandler.takeRevealInput(2)).thenReturn("A1");

        GameController controller = new GameController(view, service, inputHandler);
        controller.startGame();

        verify(view).printGameFinished(false);
    }

    @Test
    void startGame_WhenRevealCellReturnsEmpty_ContinuesLoop() {
        View view = mock(View.class);
        GameService service = mock(GameService.class);
        InputHandler inputHandler = mock(InputHandler.class);

        when(inputHandler.takeGridSizeInput()).thenReturn(2);
        when(inputHandler.takeMinesInput(2)).thenReturn(1);
        when(service.getCells()).thenReturn(new Cell[2][2]);
        when(service.revealCell(anyString()))
                .thenReturn(Optional.empty())
                .thenReturn(Optional.of(true));
        when(inputHandler.takeRevealInput(2)).thenReturn("A1", "A2");

        GameController controller = new GameController(view, service, inputHandler);
        controller.startGame();

        verify(view, times(2)).printUpdatedMinefield(any());
        verify(view).printGameFinished(true);
    }
}