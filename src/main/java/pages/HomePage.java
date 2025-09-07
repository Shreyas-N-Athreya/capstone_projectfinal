package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class HomePage {
    private WebDriver driver;

    private By booksLink = By.linkText("Books");
    private By productItems = By.cssSelector(".product-item");
    private By images = By.tagName("img");
    private By searchBox = By.id("small-searchterms");
    private By searchBtn = By.cssSelector("input[value='Search']");
    private By cartLink = By.cssSelector("a.ico-cart");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void openHome() { driver.get(utils.ConfigReader.get("baseUrl")); }

    public void navigateToCategory(String category) {
        driver.findElement(By.linkText(category)).click();
    }

    public boolean hasProductListings() {
        List<WebElement> items = driver.findElements(productItems);
        return items.size() > 0;
    }

    public boolean hasBrokenImages() {
        List<WebElement> imgs = driver.findElements(images);
        for (WebElement img : imgs) {
            String w = img.getAttribute("naturalWidth");
            if (w == null || w.equals("0")) return true;
        }
        return false;
    }

    public void search(String text) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchBtn).click();
    }

    public void goToCart() {
        WaitUtils.waitClickable(cartLink).click();
    }

    // ✅ new helper method
    public void openBook(String bookName) {
        driver.findElement(By.linkText(bookName)).click();
    }
}
