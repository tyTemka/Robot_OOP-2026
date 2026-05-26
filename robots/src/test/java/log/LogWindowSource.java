package log;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LogWindowSourceTest {

    private LogWindowSource logSource;

    @BeforeEach
    void setUp() {
        logSource = new LogWindowSource(3); // Очередь на 3 сообщения
    }

    @Test
    void testAddMessage() {
        logSource.append(LogLevel.Info, "Message 1");
        assertEquals(1, logSource.size());
    }

    @Test
    void testQueueLimit() {
        // Добавляем 5 сообщений, но лимит 3
        logSource.append(LogLevel.Info, "Msg 1");
        logSource.append(LogLevel.Info, "Msg 2");
        logSource.append(LogLevel.Info, "Msg 3");
        logSource.append(LogLevel.Info, "Msg 4");
        logSource.append(LogLevel.Info, "Msg 5");

        assertEquals(3, logSource.size()); // Должно быть только 3 сообщения
    }

    @Test
    void testGetAllMessages() {
        logSource.append(LogLevel.Debug, "First");
        logSource.append(LogLevel.Debug, "Second");

        List<LogEntry> all = new ArrayList<>();
        logSource.all().forEach(all::add);

        assertEquals(2, all.size());
        assertEquals("First", all.get(0).getMessage());
        assertEquals("Second", all.get(1).getMessage());
    }
}