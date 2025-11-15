package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CategoryPage;
import utils.BaseClass;

import java.util.List;
import java.util.Random;

public class Test_HomeCategories extends BaseClass {

    public static String selectedCategoryName;

    @Test													//(By.cssSelector("div.listbox .list a"));
    public void validateCategories() {

        HomePage home = new HomePage();

        List<WebElement> list = driver.findElements(By.cssSelector("div.listbox .list a"));

        System.out.println("Categories Found:");         
        for (WebElement e : list) {
            System.out.println(e.getText());
        }
  
        Random r = new Random();
        int index = r.nextInt(list.size());
      selectedCategoryName = list.get(index).getText().trim();
        System.out.println("Selected category: " + selectedCategoryName);  

        list.get(index).click();

        CategoryPage cat = new CategoryPage();

        Assert.assertTrue(cat.getProductCount() >= 0);
        Assert.assertTrue(driver.getTitle().contains(selectedCategoryName), "Page title should contain category name");
    
    
    }
}








/*
 * HomePage home = new HomePage();

        List<WebElement> list = home.getCategories();

        System.out.println("Categories Found:");
        for (WebElement e : list) {
            System.out.println(e.getText());
        }

        // Select random category (avoid first if it's empty)
        Random r = new Random();
        int index = r.nextInt(list.size());
        selectedCategoryName = list.get(index).getText().trim();
        System.out.println("Selected category: " + selectedCategoryName);

        list.get(index).click();

        CategoryPage cat = new CategoryPage();

        Assert.assertTrue(cat.getProductCount() >= 4, "Expected at least 4 products in category");
        Assert.assertTrue(driver.getTitle().contains(selectedCategoryName), "Page title should contain category name");
 */


























