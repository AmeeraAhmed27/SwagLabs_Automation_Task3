package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private WebDriver driver;

    private By cartIcon = By.className("shopping_cart_link");
    private By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) { this.driver = driver; }

    public boolean isCartDisplayed() { return driver.findElement(cartIcon).isDisplayed(); }
    public int getProductCount() { return driver.findElements(inventoryItems).size(); }
}
