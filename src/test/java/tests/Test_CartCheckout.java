package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.RegistrationPage;
import utils.BaseClass;
import utils.CSVReader;

public class Test_CartCheckout extends BaseClass {

    @Test
    public void validateCartAndCheckout() throws InterruptedException {

        driver.findElement(By.cssSelector(".cart-label")).click();

        CartPage cart = new CartPage();
         Thread.sleep(6000);      
         
        
        System.out.println("Cart items: " + cart.cartItems.size());

        Assert.assertTrue(cart.cartItems.size() >= 1, "Expected at least 1 item in cart");

        if (cart.quantities.size() > 0) {
            Assert.assertEquals(cart.quantities.get(0).getAttribute("value"), "1", "Quantity should be 1");
        }

        driver.findElement(By.id("checkout")).click();

        String[] data = CSVReader.readCSV("testdata.csv");
        if (data == null) {
            System.out.println("testdata.csv not found or empty");
            return;
        }

        RegistrationPage reg = new RegistrationPage();

        reg.firstName.sendKeys(data[0]);
        reg.lastName.sendKeys(data[1]);
        reg.email.sendKeys(data[2]);
        reg.password.sendKeys(data[3]);
        reg.confirmPassword.sendKeys(data[3]);

       
        System.out.println("Reached payment/registration step - stopping before placing order");
    }
}
