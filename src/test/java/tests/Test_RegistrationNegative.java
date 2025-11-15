package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utils.BaseClass;
import utils.ScreenshotUtil;

public class Test_RegistrationNegative extends BaseClass {

    @Test
    public void negativeRegistration() {

        driver.findElement(By.cssSelector(".ico-register")).click();

        RegistrationPage reg = new RegistrationPage();

     //   reg.firstName.sendKeys("Ramu");
        reg.lastName.sendKeys("kalyan");
        reg.email.sendKeys("ramukalyan@example.com");
        reg.password.sendKeys("ramu12345");
        reg.confirmPassword.sendKeys("ramu12345");

        reg.registerBtn.click();

        try {
            Assert.assertTrue(reg.errorMessage.isDisplayed(), "Expected validation error to be visible");
            System.out.println("Error Message: " + reg.errorMessage.getText());
        } catch (AssertionError e) {
            ScreenshotUtil.capture("RegistrationFailure");
            Assert.fail("Expected error message not shown");
        }
    }
}
