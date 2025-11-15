package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseClass;

public class RegistrationPage {

    @FindBy(id="FirstName")
    public WebElement firstName;

    @FindBy(id="LastName")
    public WebElement lastName;

    @FindBy(id="Email")
    public WebElement email;

    @FindBy(id="Password")
    public WebElement password;

    @FindBy(id="ConfirmPassword")
    public WebElement confirmPassword;

    @FindBy(id="register-button")
    public WebElement registerBtn;

    @FindBy(css=".field-validation-error, .validation-summary-errors li")
    public WebElement errorMessage;

    public RegistrationPage() {
        PageFactory.initElements(BaseClass.driver,this);
    }
}
