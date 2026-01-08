import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class UserLogin {

    WebDriver driver;

    public UserLogin(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   public void geturl(){
       driver.get("https://www.flipkart.com/");
   }
   //Page Factory
    @FindBy(xpath="(//a[@title='Login'])[1]")
    WebElement Login;

    public  void loginPath(){
        Login.click();
    }

    @FindBy(xpath="(//div/span[@class='OqYNhN'])[4]")
    WebElement womensection;



    public  void womensection(){
        Actions action = new Actions(driver);
        action.moveToElement(womensection).build().perform();
    }

    @FindBy(css=".c3Bd2c")
    WebElement errorElement;

    public void errorLogin(String phonenumber){
        errorElement.sendKeys(phonenumber);
    }

    @FindBy(xpath="//button[text()='Request OTP']")
    WebElement getotp;

    public  void getotp() throws InterruptedException {
        Thread.sleep(1000);
        getotp.click();
    }

    @FindBy(xpath="//span[text()='Please enter valid Email ID/Mobile number']")
    WebElement geterrorvalidation;

    public String geterrortext(){
       return geterrorvalidation.getText();
    }



    }

