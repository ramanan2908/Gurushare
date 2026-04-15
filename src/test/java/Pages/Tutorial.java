package Pages;

import BaseTest.Base;
import org.openqa.selenium.By;
import utilities.CommonUtils;

public class Tutorial extends Base {

    public Tutorial(){
        super();
    }

    public By names = By.name("name");
    public By email = By.id("email");
    public By genders = By.xpath("//label[text()='Male']/preceding-sibling::input[@name='gender']");

    public void enter_name(String fname){
        CommonUtils.type_Values(names, fname);
    }

    public void enter_email(String emailid){
        CommonUtils.type_Values(email, emailid);
    }

    public void select_gender(){
        CommonUtils.click_element_by_locator(genders);
    }


}
