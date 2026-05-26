package gui;

import java.io.*;
import java.nio.file.*;

public class ProfileManager {
    // Константы: имя файла и имя папки для сохранения
    private static final String PROFILE_FILE = "profile.ser";
    private static final String PROFILE_DIR = ".robots";

    public static void saveProfile(Profile profile) {
        try {
            // Создаем директорию если её нет
            Path profilePath = Paths.get(System.getProperty("user.home"), PROFILE_DIR);
            if (!Files.exists(profilePath)) {
                Files.createDirectories(profilePath);
            }

            // Сохраняем профиль
            File file = new File(profilePath.toString(), PROFILE_FILE);
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(profile);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Profile loadProfile() {
        try {
            // Строим полный путь к файлу
            File file = new File(Paths.get(System.getProperty("user.home"), PROFILE_DIR).toString(), PROFILE_FILE);
            if (!file.exists()) {
                return null;
            }

            // Открываем поток для чтения и загружаем объект
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (Profile) ois.readObject(); // Десериализация из файла
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean hasProfile() {
        File file = new File(Paths.get(System.getProperty("user.home"), PROFILE_DIR).toString(), PROFILE_FILE);
        return file.exists();
    }

    public static void deleteProfile() {
        try {
            File file = new File(Paths.get(System.getProperty("user.home"), PROFILE_DIR).toString(), PROFILE_FILE);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}