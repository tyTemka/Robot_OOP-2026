package log;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LogEntryTest {

    @Test
    void testGetMessage() {
        LogEntry entry = new LogEntry(LogLevel.Info, "Hello");
        assertEquals("Hello", entry.getMessage());
    }

    @Test
    void testGetLevel() {
        LogEntry entry = new LogEntry(LogLevel.Error, "Error!");
        assertEquals(LogLevel.Error, entry.getLevel());
    }
}