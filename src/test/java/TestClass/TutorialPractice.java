package TestClass;

import BaseTest.Base;
import Pages.FLogin;
import Pages.Tutorial;
import driver.DriverHandler;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TutorialPractice extends Base {

    protected WebDriver driver;


    public TutorialPractice(){
        //this.driver= DriverHandler.getDriver();
        super();
    }

    Tutorial tut = new Tutorial();


    @Test(groups = {"smoke"})
    public void tutorial_details() throws InterruptedException {

        tut.enter_name("Ramanan");
        tut.enter_email("ramanan2999");
        tut.select_gender();
        Thread.sleep(5000);
    }

    @Test(groups = {"sanity"})
    public void tutorial_details_invalid() throws InterruptedException {

        tut.enter_name("Rams");
        tut.enter_email("2999");
        tut.select_gender();
        Thread.sleep(5000);
    }

}
