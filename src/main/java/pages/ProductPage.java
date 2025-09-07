package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;
    private By addToCartBtn = By.cssSelector("input[value='Add to cart']");
    private By successBar = By.cssSelector("p.content");

    public ProductPage(WebDriver driver) { this.driver = driver; }

    public void addToCart() {
        WaitUtils.waitClickable(addToCartBtn).click();
    }

    public String getAddToCartMessage() {
        try { return WaitUtils.waitVisible(successBar).getText(); } catch (Exception e) { return ""; }
    }
}
