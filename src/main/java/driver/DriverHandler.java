package driver;

import org.openqa.selenium.WebDriver;

public class DriverHandler {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void setDriver(WebDriver driverObj){
        driver.set(driverObj);
    }

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void unload(){
        driver.remove();
    }
}
