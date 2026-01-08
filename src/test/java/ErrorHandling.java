import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Collections;

public class ErrorHandling extends BaseClass {


//    public ErrorHandling(WebDriver driver) {
//        super(driver);
//    }

   @Test(groups="errorhandlinggroup")
    public void ErrorhandleTest() throws InterruptedException {

        userlogin.loginPath();
        userlogin.errorLogin("748734884983840");
        Thread.sleep(1000);
        userlogin.getotp();
        Assert.assertEquals("Please enter valid Email ID/Mobile number",userlogin.geterrortext());




    }
    @Test
    public void ErrorHandleTest() throws InterruptedException {
        userlogin.loginPath();
    }
}
