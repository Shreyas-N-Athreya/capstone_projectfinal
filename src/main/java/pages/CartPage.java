package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;
    private By cartItems = By.cssSelector(".cart-item-row");

    public CartPage(WebDriver driver) { this.driver = driver; }

    public boolean hasItems() {
        try { return driver.findElements(cartItems).size() > 0; } catch (Exception e) { return false; }
    }
}
