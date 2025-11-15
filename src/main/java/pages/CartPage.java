package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.BaseClass;

public class CartPage {

   // @FindBy(css = ".cart-item-row, .cart-item")
	@FindBy(css="a[class='ico-cart'] span[class='cart-label']") 
    public List<WebElement> cartItems;

   // @FindBy(css = ".product-unit-price")
	//@FindBy(xpath="//span[@class='product-unit-price']") 
	@FindBy(xpath="//span[@class='price-value-74']") 
    public List<WebElement> itemPrices;

   // @FindBy(css = ".qty-input, input.qty-input, .quantity input")
//	@FindBy(xpath="//input[@name='itemquantity5957118']")
	@FindBy(css="#addtocart_74_EnteredQuantity")
    public List<WebElement> quantities;

    public CartPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }
}
