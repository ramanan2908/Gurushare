package BaseTest;

import configReader.PropertyReader;
import driver.DriverFactory;
import driver.DriverHandler;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base {

    protected WebDriver driver;

    protected Base(){
        this.driver = DriverHandler.getDriver();
    }

    @Parameters("baseurl")
    @BeforeMethod(alwaysRun = true)
    public void browserLaunch(String url){
        driver = DriverFactory.initBrow(PropertyReader.getProp("browser"));
        DriverHandler.setDriver(driver);
        DriverHandler.getDriver().get(url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        DriverHandler.getDriver().quit();
        DriverHandler.unload();
    }
}
