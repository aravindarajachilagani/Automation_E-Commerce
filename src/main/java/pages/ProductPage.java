package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseClass;

public class ProductPage {

   @FindBy(css = ".product-name h1")
	//@FindBy(linkText="14.1-inch Laptop") 
    public WebElement productName;

    @FindBy(css = ".product-price")
//	@FindBy(xpath="//span[@class='price-value-31']") 
	public WebElement price;

    @FindBy(css = "input[id^='add-to-cart-button']")
 //   @FindBy(className="button-2 product-box-add-to-cart-button")
    public WebElement addToCartBtn;

    public ProductPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }
}
