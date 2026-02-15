package ConfigReader;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            System.out.println("Test");
            FileInputStream fis = new FileInputStream(
                "src/test/resources/config/config.properties"
            );
            prop = new Properties();
            prop.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}

