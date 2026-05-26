package gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameWindowCloseTest {

    @Test
    void testGameWindowHasCloseListener() {
        GameWindow gameWindow = new GameWindow();
        // Проверяем, что у окна есть обработчик закрытия
        assertTrue(gameWindow.getInternalFrameListeners().length > 0,
                "Игровое окно должно иметь обработчик закрытия");
    }
}