package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.LoginPage;

public class CommonSteps {
    HomePage home = new HomePage(DriverFactory.getDriver());
    LoginPage login = new LoginPage(DriverFactory.getDriver());

    @Given("I open the home page")
    public void open_home() {
        home.openHome();
    }

    @Given("I open the login page")
    public void open_login() {
        login.goToLoginPage();
    }

    @Given("I open the registration page")
    public void open_register() {
        new pages.RegisterPage(DriverFactory.getDriver()).goToRegisterPage();
    }

    @When("I login with username {string} and password {string}")
    public void login(String user, String pass) {
        login.login(user, pass);
    }

    @When("I search for book {string}")
    public void search(String book) {
        home.search(book);
    }
}
