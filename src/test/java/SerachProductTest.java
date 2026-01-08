import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class SerachProductTest extends BaseClass {


    @Test
    public void serachProductTest() throws InterruptedException {

        SearchProduct search = new SearchProduct(driver);
        search.searchText();
    }


}
