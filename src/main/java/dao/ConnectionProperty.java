package dao;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * Класс формирования свойств соединения с БД по конфигурационному файлу
 */
public class ConnectionProperty {

    // Имя конфигурационного файла
    public static final String CONFIG_NAME = "config.properties";
    // Свойства конфигурации
    public static final Properties PROPERTY_CONFIG = new Properties();

    // Свойства загружаются один раз при первом обращении к классу
    static {
        ClassLoader classLoader = ConnectionProperty.class.getClassLoader();
        try (InputStream in = classLoader.getResourceAsStream("config/" + CONFIG_NAME)) {
            if (in == null) {
                throw new IOException("Не найден файл config/" + CONFIG_NAME);
            }
            PROPERTY_CONFIG.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // Получить значение параметра из конфигурации по имени свойства
    public static String getProperty(String property) {
        return PROPERTY_CONFIG.getProperty(property);
    }
}
