package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import utils.BaseClass;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test_AddToCart extends BaseClass {

    @Test
    public void addProducts() throws InterruptedException {
    	
        List<WebElement> products = driver.findElements(By.cssSelector(".product-item")); 
        Assert.assertTrue(products.size() > 0, "No products found to add to cart");

        Random r = new Random();
        List<String> added = new ArrayList<>();

       
        int size = products.size();
        int idx1 = r.nextInt(size);
        int idx2 = r.nextInt(size);
        while (idx2 == idx1 && size > 1) {
            idx2 = r.nextInt(size);
        }
        int[] picks = new int[]{idx1, idx2};

        for (int i = 0; i < picks.length; i++) {
            products = driver.findElements(By.cssSelector(".product-item")); 
            WebElement chosen = products.get(picks[i]);
            WebElement link = chosen.findElement(By.cssSelector(".product-title a"));
            String href = link.getAttribute("href");
            link.click();

            ProductPage p = new ProductPage();
          
            Thread.sleep(6000);
            
            String name = p.productName.getText().trim();
            String price = p.price.getText().trim();
            String url = driver.getCurrentUrl();

            System.out.println("Product Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("URL: " + url);

            try {
                p.addToCartBtn.click();
                // small wait for cart update
                Thread.sleep(5000);
                added.add(name + "|" + price);
            } catch (Exception e) {
                System.out.println("Skipped: Add to Cart Not Available for " + name);
            }

          driver.navigate().back();
        }

       Assert.assertTrue(added.size() >= 1, "No products were successfully added to cart");
    }
}
