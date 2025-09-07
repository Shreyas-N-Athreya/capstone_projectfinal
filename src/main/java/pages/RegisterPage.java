package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class RegisterPage {
    private WebDriver driver;
    private By first = By.id("FirstName");
    private By last = By.id("LastName");
    private By email = By.id("Email");
    private By password = By.id("Password");
    private By confirm = By.id("ConfirmPassword");
    private By registerBtn = By.id("register-button");
    private By result = By.cssSelector("div.result");
    private By errorBox = By.cssSelector("div.message-error");

    public RegisterPage(WebDriver driver) { this.driver = driver; }

    public void goToRegisterPage() { driver.get(utils.ConfigReader.get("baseUrl") + "register"); }

    public void register(String name, String mail, String pwd) {
        String[] parts = name.split(" ", 2);
        String fn = parts[0];
        String ln = parts.length>1?parts[1]:"Demo";
        WaitUtils.waitVisible(first).sendKeys(fn);
        driver.findElement(last).sendKeys(ln);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirm).sendKeys(pwd);
        driver.findElement(registerBtn).click();
    }

    public String getResult() {
        try { return WaitUtils.waitVisible(result).getText(); } catch (Exception e) { return ""; }
    }

    public String getError() {
        try { return WaitUtils.waitVisible(errorBox).getText(); } catch (Exception e) { return ""; }
    }
}
