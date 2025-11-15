package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseClass;
import java.util.List;

public class HomePage {

    @FindBy(css = ".top-menu > li > a")
    public List<WebElement> categories;

    public HomePage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public List<WebElement> getCategories() {
        return categories;
    }
}
