package gui;

import javax.swing.*;
import java.awt.*;

public class CloseConfirmationDialog {

    public static boolean confirmClose(Component parent, String windowTitle) {
        String message = "Вы действительно хотите закрыть окно \"" + windowTitle + "\"?";
        String title = "Подтверждение закрытия";

        int result = JOptionPane.showConfirmDialog(
                parent,           // Родительское окно (для позиционирования диалога)
                message,          // Текст сообщения
                title,            // Заголовок окна
                JOptionPane.YES_NO_OPTION,  // Кнопки Да/Нет
                JOptionPane.QUESTION_MESSAGE  // Иконка вопроса
        );

        return result == JOptionPane.YES_OPTION;
    }

    public static boolean confirmExit(Component parent) {
        String message = "Вы действительно хотите выйти из приложения?";
        String title = "Подтверждение выхода";

        int result = JOptionPane.showConfirmDialog(
                parent,
                message,
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        return result == JOptionPane.YES_OPTION;
    }

    // Диалог подтверждения восстановления профиля
    public static boolean confirmLoadProfile(Component parent) {
        String message = "Обнаружен сохранённый профиль приложения.\nВосстановить предыдущее состояние окон?";
        String title = "Восстановление профиля";

        int result = JOptionPane.showConfirmDialog(
                parent,
                message,
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        return result == JOptionPane.YES_OPTION;
    }
}