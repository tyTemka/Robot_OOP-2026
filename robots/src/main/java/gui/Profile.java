package gui;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Profile implements Serializable {
    private static final long serialVersionUID = 1L;

    // Хранит состояние каждого окна по имени
    private Map<String, WindowState> windowsState = new HashMap<>();

    // Внутренний класс - состояние одного окна
    public static class WindowState implements Serializable {
        private static final long serialVersionUID = 1L;

        public int x, y;
        public int width, height;
        public boolean isVisible;
        public boolean isIcon;
        public boolean isClosed;
        public boolean isMaximum;   // новое поле

        // Старый конструктор (для обратной совместимости, isMaximum = false)
        public WindowState(int x, int y, int width, int height,
                           boolean isVisible, boolean isIcon, boolean isClosed) {
            this(x, y, width, height, isVisible, isIcon, isClosed, false);
        }

        // Новый конструктор со всеми полями
        public WindowState(int x, int y, int width, int height,
                           boolean isVisible, boolean isIcon, boolean isClosed, boolean isMaximum) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isVisible = isVisible;
            this.isIcon = isIcon;
            this.isClosed = isClosed;
            this.isMaximum = isMaximum;
        }
    }

    public void saveWindowState(String windowName, WindowState state) {
        windowsState.put(windowName, state); // Сохраняем по имени
    }

    public WindowState getWindowState(String windowName) {
        return windowsState.get(windowName); // Выгружаес по имени
    }

    public boolean hasState(String windowName) {
        return windowsState.containsKey(windowName);
    }

    public Map<String, WindowState> getAllStates() {
        return new HashMap<>(windowsState);
    }

}