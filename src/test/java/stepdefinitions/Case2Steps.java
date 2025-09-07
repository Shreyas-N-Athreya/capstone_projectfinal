package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;

public class Case2Steps {
    LoginPage login = new LoginPage(DriverFactory.getDriver());

    @Then("I should see logout link")
    public void seeLogout() {
        Assert.assertTrue(login.isLogoutVisible(), "Logout not visible after login");
    }

    @Then("I should see login error message")
    public void seeLoginError() {
        String err = login.getErrorMessage();
        Assert.assertTrue(err!=null && !err.isEmpty(), "Expected login error message");
    }
}
