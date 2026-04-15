package configReader;

import constants.FrameConstants;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {

    private static Properties prop = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream(FrameConstants.CONFIG_PATH);
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("File not Found");
        }
    }
    public static String getProp(String key){
        return prop.getProperty(key);
    }
}
