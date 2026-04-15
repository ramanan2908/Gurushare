package dataProviders;

import org.testng.annotations.DataProvider;

public class FBDataProvider {

    @DataProvider(name = "fb_login_data")
    public Object[][] fb_login_data(){
        return new Object[][]{{"ramanan","Ramanan"},{"Arun","muthu"},{"Muthu","arun"}};
    }
}
