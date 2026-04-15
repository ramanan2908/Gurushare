package driver;

import configReader.PropertyReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

    public static WebDriver initBrow(String Browser){

        if (Browser.equalsIgnoreCase(PropertyReader.getProp("browser"))){
            WebDriverManager.edgedriver().setup();

            EdgeOptions options = new EdgeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--remote-allow-origins=*");
            return new EdgeDriver(options);

        } else if (Browser.equalsIgnoreCase(PropertyReader.getProp("browser"))) {
            WebDriverManager.chromedriver().setup();
            return new ChromeDriver();
        }else {
            throw new RuntimeException("Browser not Supported" +Browser);
        }
    }
}
