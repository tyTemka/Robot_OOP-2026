package gui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

// Тесты границ робота
class GameVisualizerBoundTest {

    private GameVisualizer visualizer;

    @BeforeEach
    void setUp() {
        visualizer = new GameVisualizer();
        visualizer.setSize(800, 600);
    }

    @Test
    // Робот не должен выходить за левую границу (x < 0)
    void testRobotDoesNotGoBeyondLeftBoundary() throws Exception {
        Field robotXField = GameVisualizer.class.getDeclaredField("m_robotPositionX");
        robotXField.setAccessible(true);
        robotXField.setDouble(visualizer, -50.0);

        Field robotYField = GameVisualizer.class.getDeclaredField("m_robotPositionY");
        robotYField.setAccessible(true);
        robotYField.setDouble(visualizer, 300.0);

        Method boundMethod = GameVisualizer.class.getDeclaredMethod("boundRobotPosition");
        boundMethod.setAccessible(true);
        boundMethod.invoke(visualizer);

        double robotX = robotXField.getDouble(visualizer);
        assertEquals(0.0, robotX, 0.001, "Робот не должен быть левее 0");
    }

    @Test
    // Робот не должен выходить за правую границу (x > width)
    void testRobotDoesNotGoBeyondRightBoundary() throws Exception {
        Field robotXField = GameVisualizer.class.getDeclaredField("m_robotPositionX");
        robotXField.setAccessible(true);
        robotXField.setDouble(visualizer, 900.0);

        Field robotYField = GameVisualizer.class.getDeclaredField("m_robotPositionY");
        robotYField.setAccessible(true);
        robotYField.setDouble(visualizer, 300.0);

        Method boundMethod = GameVisualizer.class.getDeclaredMethod("boundRobotPosition");
        boundMethod.setAccessible(true);
        boundMethod.invoke(visualizer);

        double robotX = robotXField.getDouble(visualizer);
        assertEquals(800.0, robotX, 0.001, "Робот не должен быть правее ширины окна");
    }

    @Test
    //Робот не должен выходить за верхнюю границу (y < 0)
    void testRobotDoesNotGoBeyondTopBoundary() throws Exception {
        Field robotXField = GameVisualizer.class.getDeclaredField("m_robotPositionX");
        robotXField.setAccessible(true);
        robotXField.setDouble(visualizer, 400.0);

        Field robotYField = GameVisualizer.class.getDeclaredField("m_robotPositionY");
        robotYField.setAccessible(true);
        robotYField.setDouble(visualizer, -30.0);

        Method boundMethod = GameVisualizer.class.getDeclaredMethod("boundRobotPosition");
        boundMethod.setAccessible(true);
        boundMethod.invoke(visualizer);

        double robotY = robotYField.getDouble(visualizer);
        assertEquals(0.0, robotY, 0.001, "Робот не должен быть выше 0");
    }

    @Test
    // Робот не должен выходить за нижнюю границу (y > height)
    void testRobotDoesNotGoBeyondBottomBoundary() throws Exception {
        Field robotXField = GameVisualizer.class.getDeclaredField("m_robotPositionX");
        robotXField.setAccessible(true);
        robotXField.setDouble(visualizer, 400.0);

        Field robotYField = GameVisualizer.class.getDeclaredField("m_robotPositionY");
        robotYField.setAccessible(true);
        robotYField.setDouble(visualizer, 700.0);

        Method boundMethod = GameVisualizer.class.getDeclaredMethod("boundRobotPosition");
        boundMethod.setAccessible(true);
        boundMethod.invoke(visualizer);

        double robotY = robotYField.getDouble(visualizer);
        assertEquals(600.0, robotY, 0.001, "Робот не должен быть ниже высоты окна");
    }

    @Test
    // Робот в пределах границ не должен изменять позицию
    void testRobotInsideBoundsDoesNotChange() throws Exception {
        Field robotXField = GameVisualizer.class.getDeclaredField("m_robotPositionX");
        robotXField.setAccessible(true);
        robotXField.setDouble(visualizer, 400.0);

        Field robotYField = GameVisualizer.class.getDeclaredField("m_robotPositionY");
        robotYField.setAccessible(true);
        robotYField.setDouble(visualizer, 300.0);

        Method boundMethod = GameVisualizer.class.getDeclaredMethod("boundRobotPosition");
        boundMethod.setAccessible(true);
        boundMethod.invoke(visualizer);

        double robotX = robotXField.getDouble(visualizer);
        double robotY = robotYField.getDouble(visualizer);

        assertEquals(400.0, robotX, 0.001, "X не должен измениться");
        assertEquals(300.0, robotY, 0.001, "Y не должен измениться");
    }
}