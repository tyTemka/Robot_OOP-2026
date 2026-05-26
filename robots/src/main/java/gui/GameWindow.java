package gui;

import java.awt.BorderLayout;
import javax.swing.JPanel;

public class GameWindow extends ConfirmCloseInternalFrame {
    public static final String WINDOW_NAME = "GameWindow";
    private final GameVisualizer m_visualizer;

    public GameWindow() {
        // Вызов конструктора базового класса с параметрами окна
        super("Игровое поле", true, true, true, true);

        m_visualizer = new GameVisualizer();

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(m_visualizer, BorderLayout.CENTER);
        getContentPane().add(panel);

        setSize(600, 500);

        // Весь блок addInternalFrameListener убран – он теперь в базовом классе
    }

    public String getWindowName() {
        return WINDOW_NAME;
    }
}