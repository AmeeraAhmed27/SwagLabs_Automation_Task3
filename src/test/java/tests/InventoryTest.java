package tests;

import Pages.InventoryPage;
import Pages.LoginPage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @Test
    public void testInventoryPageElements() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Swag Labs", "Page title does not match!");

        Assert.assertTrue(inventoryPage.isCartDisplayed(), "The cart icon should be visible.");

        int expectedProductCount = 6;
        int actualProductCount = inventoryPage.getProductCount();
        Assert.assertEquals(actualProductCount, expectedProductCount, "Product count is incorrect!");
    }
}