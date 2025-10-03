package utilis;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load properties when the class is first used
    static {
        try {
            String path = System.getProperty("user.dir")+"//resources//config.properties";
            FileInputStream fis = new FileInputStream(path);
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load config.properties: " + e.getMessage());
        }
    }
    
    

    // Public method to get property by key
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
