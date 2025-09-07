package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;
    private By email = By.id("Email");
    private By password = By.id("Password");
    private By loginBtn = By.cssSelector("input.button-1.login-button");
    private By logoutLink = By.linkText("Log out");
    private By errorBox = By.cssSelector("div.message-error");

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public void goToLoginPage() { driver.get(utils.ConfigReader.get("baseUrl") + "login"); }

    public void login(String user, String pass) {
        WaitUtils.waitVisible(email).clear();
        driver.findElement(email).sendKeys(user);
        WaitUtils.waitVisible(password).clear();
        driver.findElement(password).sendKeys(pass);
        WaitUtils.waitClickable(loginBtn).click();
    }

    public boolean isLogoutVisible() {
        try { return WaitUtils.waitVisible(logoutLink).isDisplayed(); } catch (Exception e) { return false; }
    }

    public String getErrorMessage() {
        try { return WaitUtils.waitVisible(errorBox).getText(); } catch (Exception e) { return ""; }
    }
}
