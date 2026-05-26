package gui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты восстановления профиля")
class ProfileRestoreTest {

    private MainApplicationFrame frame;
    private Profile testProfile;

    @BeforeEach
    void setUp() {
        frame = new MainApplicationFrame();
        testProfile = new Profile();
    }

    @AfterEach
    void tearDown() {
        if (frame != null) {
            frame.dispose();
        }
    }

    @Test
    @DisplayName("Профиль должен сохранять позицию окна")
    void testProfileSavesWindowPosition() {
        Profile.WindowState state = new Profile.WindowState(100, 200, 500, 400, true, false, false);

        assertEquals(100, state.x);
        assertEquals(200, state.y);
    }

    @Test
    @DisplayName("Профиль должен сохранять размер окна")
    void testProfileSavesWindowSize() {
        Profile.WindowState state = new Profile.WindowState(100, 200, 800, 600, true, false, false);

        assertEquals(800, state.width);
        assertEquals(600, state.height);
    }

    @Test
    @DisplayName("Профиль должен сохранять состояние 'свернуто'")
    void testProfileSavesIconifiedState() {
        Profile.WindowState state = new Profile.WindowState(0, 0, 100, 100, true, true, false);

        assertTrue(state.isIcon, "Должно сохраняться свернутое состояние");
    }

    @Test
    @DisplayName("Профиль должен сохранять состояние 'закрыто'")
    void testProfileSavesClosedState() {
        Profile.WindowState state = new Profile.WindowState(0, 0, 100, 100, false, false, true);

        assertTrue(state.isClosed, "Должно сохраняться закрытое состояние");
    }

    @Test
    @DisplayName("Профиль должен сохранять видимость окна")
    void testProfileSavesVisibility() {
        Profile.WindowState visibleState = new Profile.WindowState(0, 0, 100, 100, true, false, false);
        Profile.WindowState invisibleState = new Profile.WindowState(0, 0, 100, 100, false, false, false);

        assertTrue(visibleState.isVisible);
        assertFalse(invisibleState.isVisible);
    }

    @Test
    @DisplayName("Метод saveProfile существует в MainApplicationFrame")
    void testSaveProfileMethodExists() throws Exception {
        Method saveProfile = MainApplicationFrame.class.getDeclaredMethod("saveProfile");
        saveProfile.setAccessible(true);

        assertNotNull(saveProfile);
        assertEquals(void.class, saveProfile.getReturnType());
    }

    @Test
    @DisplayName("Метод restoreProfile существует в MainApplicationFrame")
    void testRestoreProfileMethodExists() throws Exception {
        Method restoreProfile = MainApplicationFrame.class.getDeclaredMethod("restoreProfile");
        restoreProfile.setAccessible(true);

        assertNotNull(restoreProfile);
        assertEquals(void.class, restoreProfile.getReturnType());
    }

    @Test
    @DisplayName("Метод loadProfileIfExists существует в MainApplicationFrame")
    void testLoadProfileIfExistsMethodExists() throws Exception {
        Method loadProfileIfExists = MainApplicationFrame.class.getDeclaredMethod("loadProfileIfExists");
        loadProfileIfExists.setAccessible(true);

        assertNotNull(loadProfileIfExists);
        assertEquals(void.class, loadProfileIfExists.getReturnType());
    }

    @Test
    @DisplayName("MainApplicationFrame имеет поле currentProfile")
    void testMainFrameHasCurrentProfileField() throws Exception {
        Field currentProfile = MainApplicationFrame.class.getDeclaredField("currentProfile");
        currentProfile.setAccessible(true);

        assertNotNull(currentProfile);
        assertEquals(Profile.class, currentProfile.getType());
    }

    @Test
    @DisplayName("MainApplicationFrame имеет поле logWindow")
    void testMainFrameHasLogWindowField() throws Exception {
        Field logWindow = MainApplicationFrame.class.getDeclaredField("logWindow");
        logWindow.setAccessible(true);

        assertNotNull(logWindow);
        assertEquals(LogWindow.class, logWindow.getType());
    }

    @Test
    @DisplayName("MainApplicationFrame имеет поле gameWindow")
    void testMainFrameHasGameWindowField() throws Exception {
        Field gameWindow = MainApplicationFrame.class.getDeclaredField("gameWindow");
        gameWindow.setAccessible(true);

        assertNotNull(gameWindow);
        assertEquals(GameWindow.class, gameWindow.getType());
    }
}