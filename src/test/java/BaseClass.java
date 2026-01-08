import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public WebDriver driver;
    public UserLogin userlogin;


    public WebDriver IntializeDriver() throws IOException
    {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/Global.properties");
        prop.load(fis);
        String browser = prop.getProperty("browser");
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        }
        return driver;

    }
    @BeforeMethod(alwaysRun = true)
    public UserLogin launchapplication() throws IOException {
        IntializeDriver();
        userlogin =  new UserLogin(driver);
        userlogin.geturl();
        return userlogin ;
    }

    public String getScreenshot(String TestcaseName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source=  ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir")+"\\reports\\"+TestcaseName+".png");
        FileUtils.copyFile(source,file);
        return System.getProperty("user.dir")+"\\reports\\" +TestcaseName+ ".png";
    }
    @AfterMethod(alwaysRun = true)
    public UserLogin closebrowser()
    {
        driver.quit();
        return userlogin;
    }

}
