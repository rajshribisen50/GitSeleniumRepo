import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchProduct extends UserLogin {


    public SearchProduct(WebDriver driver) {
        super(driver);
    }

    @FindBy(css=".lNPl8b")
    WebElement SerachProduct;



    public void searchText(){
        SerachProduct.click();
    }




}
