package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class SearchPage {
    private WebDriver driver;
    private By firstResult = By.cssSelector(".product-title a");

    public SearchPage(WebDriver driver) { this.driver = driver; }

    public void selectFirstResult() { WaitUtils.waitClickable(firstResult).click(); }
}
