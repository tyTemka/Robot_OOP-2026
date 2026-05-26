package log;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LogLevelTest {

    @Test
    void testLevelValues() {
        assertEquals(0, LogLevel.Trace.level());
        assertEquals(1, LogLevel.Debug.level());
        assertEquals(2, LogLevel.Info.level());
        assertEquals(3, LogLevel.Warning.level());
        assertEquals(4, LogLevel.Error.level());
        assertEquals(5, LogLevel.Fatal.level());
    }
}