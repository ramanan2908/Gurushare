package Pages;

import BaseTest.Base;
import org.openqa.selenium.By;
import utilities.CommonUtils;

public class FLogin extends Base {

    public FLogin(){
        super();
    }

    public By email = By.name("email");
    public By password = By.id("pass");
    public By Login = By.name("login");

    public void setEmail(String input){
        CommonUtils.type_Values(email, input);
    }

    public void setPassword(String input){
        CommonUtils.type_Values(password, input);
    }

    public void setLogin(){
        CommonUtils.click_element_by_locator(Login);
    }


}
