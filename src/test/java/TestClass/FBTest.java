package TestClass;

import BaseTest.Base;
import Pages.FLogin;
import dataProviders.FBDataProvider;
import driver.DriverHandler;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FBTest extends Base {

    protected WebDriver driver;

    public FBTest(){
        this.driver= DriverHandler.getDriver();
    }

    FLogin login = new FLogin();


    @Test(dataProvider = "fb_login_data", dataProviderClass = FBDataProvider.class)
    public void fb_login_invalid(String input1, String input2) throws InterruptedException {

        login.setEmail(input1);
        login.setPassword(input2);
        login.setLogin();
        Thread.sleep(10000);

    }
    }



