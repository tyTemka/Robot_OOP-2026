package gui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;
import static org.junit.jupiter.api.Assertions.*;

class GameVisualizerTest {

    private GameVisualizer visualizer;

    @BeforeEach
    void setUp() {
        visualizer = new GameVisualizer();
        visualizer.setSize(800, 600);
    }

    @Test
    void testDistance() throws Exception {
        Method distance = GameVisualizer.class.getDeclaredMethod("distance",
                double.class, double.class, double.class, double.class);
        distance.setAccessible(true);

        double result = (double) distance.invoke(null, 0.0, 0.0, 3.0, 4.0);
        assertEquals(5.0, result);
    }

    @Test
    void testAngleTo() throws Exception {
        Method angleTo = GameVisualizer.class.getDeclaredMethod("angleTo",
                double.class, double.class, double.class, double.class);
        angleTo.setAccessible(true);

        double result = (double) angleTo.invoke(null, 0.0, 0.0, 1.0, 0.0);
        assertEquals(0.0, result);
    }

    @Test
    void testNormalizeAngle() throws Exception {
        Method normalize = GameVisualizer.class.getDeclaredMethod("asNormalizedRadians", double.class);
        normalize.setAccessible(true);

        // 360 градусов = 2пи радиан, должно стать 0
        double result = (double) normalize.invoke(null, 2 * Math.PI);
        assertEquals(0.0, result, 0.001);

        // -90 градусов = -пи/2, должно стать 3пи/2
        result = (double) normalize.invoke(null, -Math.PI / 2);
        assertEquals(3 * Math.PI / 2, result, 0.001);
    }

    @Test
    void testApplyLimits() throws Exception {
        Method applyLimits = GameVisualizer.class.getDeclaredMethod("applyLimits",
                double.class, double.class, double.class);
        applyLimits.setAccessible(true);

        // Значение в пределах
        double result = (double) applyLimits.invoke(null, 5.0, 0.0, 10.0);
        assertEquals(5.0, result);

        // Значение ниже минимума
        result = (double) applyLimits.invoke(null, -1.0, 0.0, 10.0);
        assertEquals(0.0, result);

        // Значение выше максимума
        result = (double) applyLimits.invoke(null, 15.0, 0.0, 10.0);
        assertEquals(10.0, result);
    }
}