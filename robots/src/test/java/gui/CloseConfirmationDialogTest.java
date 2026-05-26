package gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Тесты диалогов подтверждения
class CloseConfirmationDialogTest {

    @Test
   // Метод confirmClose существует и возвращает boolean
    void testConfirmCloseMethodExists() throws Exception {
        java.lang.reflect.Method method = CloseConfirmationDialog.class.getMethod(
                "confirmClose", java.awt.Component.class, String.class);

        assertNotNull(method);
        assertEquals(boolean.class, method.getReturnType());
    }

    @Test
    // Метод confirmExit существует и возвращает boolean
    void testConfirmExitMethodExists() throws Exception {
        java.lang.reflect.Method method = CloseConfirmationDialog.class.getMethod(
                "confirmExit", java.awt.Component.class);

        assertNotNull(method);
        assertEquals(boolean.class, method.getReturnType());
    }

    @Test
    // Метод confirmLoadProfile существует и возвращает boolean
    void testConfirmLoadProfileMethodExists() throws Exception {
        java.lang.reflect.Method method = CloseConfirmationDialog.class.getMethod(
                "confirmLoadProfile", java.awt.Component.class);

        assertNotNull(method);
        assertEquals(boolean.class, method.getReturnType());
    }

    @Test
    // Класс имеет все три метода подтверждения
    void testClassHasAllConfirmationMethods() {
        java.lang.reflect.Method[] methods = CloseConfirmationDialog.class.getDeclaredMethods();

        boolean hasConfirmClose = false;
        boolean hasConfirmExit = false;
        boolean hasConfirmLoadProfile = false;

        for (java.lang.reflect.Method method : methods) {
            String name = method.getName();
            if (name.equals("confirmClose")) hasConfirmClose = true;
            if (name.equals("confirmExit")) hasConfirmExit = true;
            if (name.equals("confirmLoadProfile")) hasConfirmLoadProfile = true;
        }

        assertTrue(hasConfirmClose, "Должен быть метод confirmClose");
        assertTrue(hasConfirmExit, "Должен быть метод confirmExit");
        assertTrue(hasConfirmLoadProfile, "Должен быть метод confirmLoadProfile");
    }
}