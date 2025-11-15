package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseClass;
import java.util.List;

public class CategoryPage {

    @FindBy(css = ".product-item")
    public List<WebElement> products;

    public CategoryPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public int getProductCount() {
        return products.size();
    }
}
