package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class LoadConfig {
    private static Properties p;
    private static final String CONFIG_PATH = ".\\src\\test\\resources\\Config.properties\\config.property";

    private LoadConfig() {} // prevent instantiation

    public static Properties loadConfig() throws IOException {
        FileInputStream fis = new FileInputStream(CONFIG_PATH);
        p = new Properties();
        p.load(fis);
        fis.close();
        return p;
    }
    

    public static void storeConfig(String key, String value) throws IOException {
        if (p == null) {
            loadConfig(); // Load existing properties
        }
        FileOutputStream fos = new FileOutputStream(CONFIG_PATH);
        p.setProperty(key, value);
        p.store(fos, null);
        fos.close();
    }
}
