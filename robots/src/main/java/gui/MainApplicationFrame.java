package gui;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyVetoException;
import java.util.Map;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import log.Logger;

public class MainApplicationFrame extends JFrame {
    private final JDesktopPane desktopPane = new JDesktopPane();
    private LogWindow logWindow;
    private GameWindow gameWindow;
    private Profile currentProfile;

    public MainApplicationFrame() {
        int inset = 50;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setBounds(inset, inset,
                screenSize.width - inset * 2,
                screenSize.height - inset * 2);
        setContentPane(desktopPane);

        // Загружаем профиль
        loadProfileIfExists();

        // Создаем окна
        if (logWindow == null) {
            logWindow = createLogWindow();
            addWindow(logWindow);
        }
        if (gameWindow == null) {
            gameWindow = new GameWindow();
            gameWindow.setSize(400, 400);
            addWindow(gameWindow);
        }

        setJMenuBar(createMenuBar());

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitApplication();
            }
        });
    }

    protected LogWindow createLogWindow() {
        LogWindow logWindow = new LogWindow(Logger.getDefaultLogSource());
        logWindow.setLocation(10, 10);
        logWindow.setSize(300, 800);
        setMinimumSize(logWindow.getSize());
        logWindow.pack();
        Logger.debug("Протокол работает");
        return logWindow;
    }

    protected void addWindow(JInternalFrame frame) {
        desktopPane.add(frame);
        frame.setVisible(true);
    }

    protected void removeWindow(JInternalFrame frame) {
        desktopPane.remove(frame);
    }

    // Сохранение профиля
    private void saveProfile() {
        Profile profile = new Profile();

        if (logWindow != null) {
            Rectangle bounds = getRealWindowBounds(logWindow);
            Profile.WindowState logState = new Profile.WindowState(
                    bounds.x, bounds.y, bounds.width, bounds.height,
                    logWindow.isVisible(),
                    logWindow.isIcon(),
                    logWindow.isClosed(),
                    logWindow.isMaximum()   // сохраняем флаг максимизации
            );
            profile.saveWindowState(LogWindow.WINDOW_NAME, logState);
        }

        if (gameWindow != null) {
            Rectangle bounds = getRealWindowBounds(gameWindow);
            Profile.WindowState gameState = new Profile.WindowState(
                    bounds.x, bounds.y, bounds.width, bounds.height,
                    gameWindow.isVisible(),
                    gameWindow.isIcon(),
                    gameWindow.isClosed(),
                    gameWindow.isMaximum()
            );
            profile.saveWindowState(GameWindow.WINDOW_NAME, gameState);
        }

        // Главное окно
        Profile.WindowState mainState = new Profile.WindowState(
                getX(), getY(), getWidth(), getHeight(),
                isVisible(), false, false, false
        );
        profile.saveWindowState("MainFrame", mainState);

        ProfileManager.saveProfile(profile);
    }

    // Загрузка профиля с подтверждением
    private void loadProfileIfExists() {
        if (ProfileManager.hasProfile()) {
            if (CloseConfirmationDialog.confirmLoadProfile(this)) {
                currentProfile = ProfileManager.loadProfile();
                if (currentProfile != null) {
                    restoreProfile();
                }
            } else {
                // Если пользователь отказался, удаляем старый профиль
                ProfileManager.deleteProfile();
            }
        }
    }

    // Восстановление состояния окон из профиля
    private void restoreProfile() {
        if (currentProfile.hasState(GameWindow.WINDOW_NAME)) {
            Profile.WindowState state = currentProfile.getWindowState(GameWindow.WINDOW_NAME);
            gameWindow = new GameWindow();

            // 1. Сбросить максимизацию и иконку
            safeSetMaximum(gameWindow, false);
            try { gameWindow.setIcon(false); } catch (PropertyVetoException e) {}

            // 2. Установить нормальные границы
            gameWindow.setBounds(state.x, state.y, state.width, state.height);

            // 3. Восстановить максимизацию
            if (state.isMaximum) {
                safeSetMaximum(gameWindow, true);
            }

            // 4. Восстановить иконификацию (отложенно)
            if (state.isIcon) {
                SwingUtilities.invokeLater(() -> {
                    try { gameWindow.setIcon(true); } catch (PropertyVetoException e) {}
                });
            }

            if (state.isClosed) {
                gameWindow.setVisible(false);
                removeWindow(gameWindow);
            } else {
                gameWindow.setVisible(state.isVisible);
                addWindow(gameWindow);
            }
        }
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(createFileMenu());
        menuBar.add(createLookAndFeelMenu());
        menuBar.add(createTestMenu());
        return menuBar;
    }

    private JMenu createFileMenu() {
        JMenu fileMenu = new JMenu("Файл");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem exitItem = new JMenuItem("Выйти", KeyEvent.VK_X);
        exitItem.addActionListener((event) -> {
            exitApplication();
        });
        fileMenu.add(exitItem);

        return fileMenu;
    }

    private JMenu createLookAndFeelMenu() {
        JMenu lookAndFeelMenu = new JMenu("Режим отображения");
        lookAndFeelMenu.setMnemonic(KeyEvent.VK_V);

        lookAndFeelMenu.add(createSystemLookAndFeelMenuItem());
        lookAndFeelMenu.add(createCrossplatformLookAndFeelMenuItem());

        return lookAndFeelMenu;
    }

    private JMenuItem createSystemLookAndFeelMenuItem() {
        JMenuItem systemLookAndFeel = new JMenuItem("Системная схема", KeyEvent.VK_S);
        systemLookAndFeel.addActionListener((event) -> {
            setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            this.invalidate();
        });
        return systemLookAndFeel;
    }

    private JMenuItem createCrossplatformLookAndFeelMenuItem() {
        JMenuItem crossplatformLookAndFeel = new JMenuItem("Универсальная схема", KeyEvent.VK_S);
        crossplatformLookAndFeel.addActionListener((event) -> {
            setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            this.invalidate();
        });
        return crossplatformLookAndFeel;
    }

    private JMenu createTestMenu() {
        JMenu testMenu = new JMenu("Тесты");
        testMenu.setMnemonic(KeyEvent.VK_T);

        JMenuItem addLogMessageItem = new JMenuItem("Сообщение в лог", KeyEvent.VK_S);
        addLogMessageItem.addActionListener((event) -> {
            Logger.debug("Новая строка");
        });
        testMenu.add(addLogMessageItem);

        return testMenu;
    }

    private void setLookAndFeel(String className) {
        try {
            UIManager.setLookAndFeel(className);
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Обработка выхода
    private void exitApplication() {
        if (CloseConfirmationDialog.confirmExit(this)) {
            saveProfile(); // Сохраняем профиль перед выходом
            System.exit(0);
        }
    }

    private void safeSetMaximum(JInternalFrame frame, boolean max) {
        try {
            frame.setMaximum(max);
        } catch (PropertyVetoException e) {
            // игнорируем – veto не должно мешать восстановлению
        }
    }
    private JInternalFrame findWindowByName(String name) {
        if (LogWindow.WINDOW_NAME.equals(name)) return logWindow;
        if (GameWindow.WINDOW_NAME.equals(name)) return gameWindow;
        // если появятся другие окна – добавить сюда
        return null;
    }

    private Rectangle getRealWindowBounds(JInternalFrame window) {
        // Если окно развернуто или свернуто в значок, берем его "нормальные" сохраненные границы
        if (window.isMaximum() || window.isIcon()) {
            Rectangle normalBounds = window.getNormalBounds();
            if (normalBounds != null) {
                return normalBounds;
            }
        }
        // Иначе возвращаем его текущие границы
        return window.getBounds();
    }

}