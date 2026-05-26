package log;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.util.LinkedList;
import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {

    @BeforeEach
    void clearLog() throws Exception {
        // Очищаем лог перед каждым тестом
        LogWindowSource source = Logger.getDefaultLogSource();
        Field messagesField = LogWindowSource.class.getDeclaredField("m_messages");
        messagesField.setAccessible(true);
        LinkedList<?> messages = (LinkedList<?>) messagesField.get(source);
        messages.clear();
    }

    @Test
    void testDebug() {
        Logger.debug("Test message");

        LogWindowSource source = Logger.getDefaultLogSource();
        assertEquals(1, source.size());

        LogEntry entry = source.all().iterator().next();
        assertEquals("Test message", entry.getMessage());
        assertEquals(LogLevel.Debug, entry.getLevel());
    }

    @Test
    void testError() {
        Logger.error("Error message");

        LogWindowSource source = Logger.getDefaultLogSource();
        assertEquals(1, source.size());

        LogEntry entry = source.all().iterator().next();
        assertEquals("Error message", entry.getMessage());
        assertEquals(LogLevel.Error, entry.getLevel());
    }

    @Test
    void testMultipleMessages() {
        Logger.debug("First");
        Logger.error("Second");
        Logger.debug("Third");

        LogWindowSource source = Logger.getDefaultLogSource();
        assertEquals(3, source.size());
    }
}