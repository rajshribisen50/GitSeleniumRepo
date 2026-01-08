import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class UserLoginTest extends BaseClass {

    @Test(dataProvider = "getData",groups = "loginPhonenumber")
    public void userLoginTestmethod(HashMap<String,String>input) throws InterruptedException {
        UserLogin userlogin = new UserLogin(driver);
        userlogin.loginPath();
        // userlogin.womensection();
        userlogin.errorLogin(input.get("PhoneNumber"));
        Thread.sleep(1000);
        userlogin.getotp();

    }




    @DataProvider(name = "getData")
    public Object[][] getData() {
        HashMap<String,String> map = new HashMap<>();
        map.put("PhoneNumber","0000000000");

        HashMap<String,String> map2 = new HashMap<>();
        map2.put("PhoneNumber","12345");

        HashMap<String,String> map3 = new HashMap<>();
        map3.put("PhoneNumber","abcdefghij");

        HashMap<String,String> map4 = new HashMap<>();
        map4.put("PhoneNumber","999999999999");



        return new Object[][]{
                {map},
                {map2},
                {map3},
                {map4}

        };


}}
