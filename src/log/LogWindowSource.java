package log;

import java.util.*;
import java.lang.ref.WeakReference;

/**
 * Что починить:
 * 1. Этот класс порождает утечку ресурсов (связанные слушатели оказываются
 * удерживаемыми в памяти)
 * 2. Этот класс хранит активные сообщения лога, но в такой реализации он
 * их лишь накапливает. Надо же, чтобы количество сообщений в логе было ограничено
 * величиной m_iQueueLength (т.е. реально нужна очередь сообщений
 * ограниченного размера)
 */
public class LogWindowSource {
    private final int m_iQueueLength;
    private final LinkedList<LogEntry> m_messages;  // Используем LinkedList как очередь
    private final List<WeakReference<LogChangeListener>> m_listeners; // WeakReference для предотвращения утечек
    private volatile LogChangeListener[] m_activeListeners;

    public LogWindowSource(int iQueueLength) {
        m_iQueueLength = iQueueLength;
        m_messages = new LinkedList<>();
        m_listeners = new LinkedList<>();
    }

    public void registerListener(LogChangeListener listener) {
        synchronized(m_listeners) {
            // Очищаем "мертвые" ссылки
            cleanupDeadListeners();
            m_listeners.add(new WeakReference<>(listener));
            m_activeListeners = null;
        }
    }

    public void unregisterListener(LogChangeListener listener) {
        synchronized(m_listeners) {
            Iterator<WeakReference<LogChangeListener>> iter = m_listeners.iterator();
            while (iter.hasNext()) {
                WeakReference<LogChangeListener> ref = iter.next();
                LogChangeListener l = ref.get();
                if (l == null || l == listener) {
                    iter.remove();
                }
            }
            m_activeListeners = null;
        }
    }

    private void cleanupDeadListeners() {
        synchronized(m_listeners) {
            m_listeners.removeIf(ref -> ref.get() == null);
        }
    }

    public void append(LogLevel logLevel, String strMessage) {
        LogEntry entry = new LogEntry(logLevel, strMessage);

        synchronized(m_messages) {
            // Ограничиваем размер очереди
            m_messages.add(entry);
            if (m_messages.size() > m_iQueueLength) {
                m_messages.removeFirst(); // Удаляем самое старое сообщение
            }
        }

        LogChangeListener[] activeListeners = m_activeListeners;
        if (activeListeners == null) {
            synchronized (m_listeners) {
                if (m_activeListeners == null) {
                    cleanupDeadListeners();
                    activeListeners = m_listeners.stream()
                            .map(WeakReference::get)
                            .filter(l -> l != null)
                            .toArray(LogChangeListener[]::new);
                    m_activeListeners = activeListeners;
                }
            }
        }

        if (activeListeners != null) {
            for (LogChangeListener listener : activeListeners) {
                if (listener != null) {
                    listener.onLogChanged();
                }
            }
        }
    }

    public int size() {
        synchronized(m_messages) {
            return m_messages.size();
        }
    }

    public Iterable<LogEntry> range(int startFrom, int count) {
        synchronized(m_messages) {
            if (startFrom < 0 || startFrom >= m_messages.size()) {
                return Collections.emptyList();
            }
            int indexTo = Math.min(startFrom + count, m_messages.size());
            return new ArrayList<>(m_messages.subList(startFrom, indexTo));
        }
    }

    public Iterable<LogEntry> all() {
        synchronized(m_messages) {
            return new ArrayList<>(m_messages);
        }
    }
}