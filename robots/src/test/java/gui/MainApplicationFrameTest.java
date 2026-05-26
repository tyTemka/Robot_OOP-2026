package gui;

import org.junit.jupiter.api.Test;
import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class MainApplicationFrameTest {

    @Test
    void testMenuBarHasExitItem() {
        MainApplicationFrame frame = new MainApplicationFrame();
        JMenuBar menuBar = frame.getJMenuBar();

        // Ищем меню "Файл"
        JMenu fileMenu = null;
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
            if ("Файл".equals(menuBar.getMenu(i).getText())) {
                fileMenu = menuBar.getMenu(i);
                break;
            }
        }

        assertNotNull(fileMenu, "Меню 'Файл' должно существовать");

        // Ищем пункт "Выйти"
        boolean hasExitItem = false;
        for (int i = 0; i < fileMenu.getItemCount(); i++) {
            JMenuItem item = fileMenu.getItem(i);
            if (item != null && "Выйти".equals(item.getText())) {
                hasExitItem = true;
                break;
            }
        }

        assertTrue(hasExitItem, "В меню 'Файл' должен быть пункт 'Выйти'");
    }

    @Test
    void testDefaultCloseOperation() {
        MainApplicationFrame frame = new MainApplicationFrame();
        assertEquals(JFrame.DO_NOTHING_ON_CLOSE, frame.getDefaultCloseOperation(),
                "Главное окно должно запрашивать подтверждение при закрытии");
    }
}